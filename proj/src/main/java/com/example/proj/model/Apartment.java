package com.example.proj.model;

import jakarta.persistence.Entity;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
public class Apartment extends Property {
    private Integer floor;
    private Integer buildingFloors;
    private Double monthlyMaintenance;

    public Apartment(String addr, double price, int area, int year,
                     int floor, int buildFl, double maint) {
        super(addr, price, area, year);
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
                ", yearBuilt=" + this.getYearBuilt() +
                ", utilities=" + this.getUtilities() +
                ", rooms=" + this.getRooms() +
                "floor=" + floor +
                ", buildingFloors=" + buildingFloors +
                ", monthlyMaintenance=" + monthlyMaintenance +
                '}';
    }
}
