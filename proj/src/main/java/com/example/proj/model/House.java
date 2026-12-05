package com.example.proj.model;

public class House extends Property {
    private int landAreaSqm;
    private int numberOfFloors;

    public House(String addr, double price, int area, int year,
                 int landAreaSqm, int noFl) {
        super(addr, price, area, year);
        this.landAreaSqm = landAreaSqm;
        this.numberOfFloors = noFl;
    }

    @Override
    public void accept(Visitor v) {
        v.visit(this);
        super.accept(v);
    }

    public int getLandAreaSqm() {
        return landAreaSqm;
    }

    public void setLandAreaSqm(int landAreaSqm) {
        this.landAreaSqm = landAreaSqm;
    }

    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    public void setNumberOfFloors(int numberOfFloors) {
        this.numberOfFloors = numberOfFloors;
    }

    @Override
    public String toString() {
        return "House{" +
                "address='" + this.getAddress() + '\'' +
                ", price=" + this.getPrice() +
                ", areaSqm=" + this.getAreaSqm() +
                ", yearBuilt=" + this.getYearBuilt() +
                ", utilities=" + this.getUtilities() +
                ", rooms=" + this.getRooms() +
                "landAreaSqm=" + landAreaSqm +
                ", numberOfFloors=" + numberOfFloors +
                '}';
    }
}
