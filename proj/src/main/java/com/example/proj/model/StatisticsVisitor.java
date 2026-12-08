package com.example.proj.model;

public class StatisticsVisitor implements Visitor {
    private int properties = 0, apartments = 0, houses = 0;
    private int priceCount = 0, areaCount = 0, perSqmCount = 0, maintenanceCount = 0, landCount = 0;
    private double sumPrice = 0, sumArea = 0, sumPricePerSqm = 0, sumMaintenance = 0, sumLand = 0;
    private double minPrice = Double.MAX_VALUE, maxPrice = 0;

    @Override
    public void visit(Property p) {
        properties++;
        Double price = p.getPrice();
        Integer area = p.getAreaSqm();
        if (price != null) {
            priceCount++;
            sumPrice += price;
            minPrice = Math.min(minPrice, price);
            maxPrice = Math.max(maxPrice, price);
        }
        if (area != null) {
            areaCount++;
            sumArea += area;
        }
        if (price != null && area != null && area > 0) {
            perSqmCount++;
            sumPricePerSqm += price / area;
        }
    }

    @Override
    public void visit(Apartment a) {
        visit((Property) a);
        apartments++;
        if (a.getMonthlyMaintenance() != null) {
            maintenanceCount++;
            sumMaintenance += a.getMonthlyMaintenance();
        }
    }

    @Override
    public void visit(House h) {
        visit((Property) h);
        houses++;
        if (h.getLandAreaSqm() != null) {
            landCount++;
            sumLand += h.getLandAreaSqm();
        }
    }

    private double avg(double sum, int count) {
        return count == 0 ? 0 : sum / count;
    }

    public Statistics getStatistics() {
        return new Statistics(
                properties, apartments, houses,
                priceCount == 0 ? 0 : minPrice, maxPrice,
                avg(sumPrice, priceCount),
                avg(sumPricePerSqm, perSqmCount),
                avg(sumArea, areaCount),
                avg(sumMaintenance, maintenanceCount),
                avg(sumLand, landCount)
        );
    }
}