package com.example.proj.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import jakarta.persistence.Entity;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
public class Apartment extends Property {
    private Integer floor;
    private Integer buildingFloors;
    private Double monthlyMaintenance;

    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    public Apartment(String addr, double price, int area, int rooms, int year, String contact,
                     int floor, int buildFl, double maint) {
        super(addr, price, area, rooms, year, contact);
        this.floor = floor;
        this.buildingFloors = buildFl;
        this.monthlyMaintenance = maint;
    }

    @Override
    public void accept(Visitor v) {
        v.visit(this);
        super.accept(v);
    }

    public Integer getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public Integer getBuildingFloors() {
        return buildingFloors;
    }

    public void setBuildingFloors(int buildingFloors) {
        this.buildingFloors = buildingFloors;
    }

    public Double getMonthlyMaintenance() {
        return monthlyMaintenance;
    }

    public void setMonthlyMaintenance(double monthlyMaintenance) {
        this.monthlyMaintenance = monthlyMaintenance;
    }

    @Override
    public String toString() {
        return "Apartment{" +
                "address='" + this.getAddress() + '\'' +
                ", price=" + this.getPrice() +
                ", areaSqm=" + this.getAreaSqm() +
                ", rooms=" + this.getRooms() +
                ", yearBuilt=" + this.getYearBuilt() +
                ", utilities=" + this.getUtilities() +
                ", floor=" + floor +
                ", buildingFloors=" + buildingFloors +
                ", monthlyMaintenance=" + monthlyMaintenance +
                '}';
    }

    @Override
    public void updateFrom(BaseElement other) {
        super.updateFrom(other);
        Apartment o = (Apartment) other;
        this.floor = o.floor;
        this.buildingFloors = o.buildingFloors;
        this.monthlyMaintenance = o.monthlyMaintenance;
    }
}
