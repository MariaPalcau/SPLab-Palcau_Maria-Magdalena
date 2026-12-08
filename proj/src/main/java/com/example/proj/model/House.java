package com.example.proj.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import jakarta.persistence.Entity;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
public class House extends Property {
    private Integer landAreaSqm;
    private Integer numberOfFloors;

    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    public House(String addr, double price, int area, int rooms, int year, String contact,
                 int landAreaSqm, int noFl) {
        super(addr, price, area, rooms, year, contact);
        this.landAreaSqm = landAreaSqm;
        this.numberOfFloors = noFl;
    }

    @Override
    public void accept(Visitor v) {
        v.visit(this);
        super.accept(v);
    }

    public Integer getLandAreaSqm() {
        return landAreaSqm;
    }

    public void setLandAreaSqm(int landAreaSqm) {
        this.landAreaSqm = landAreaSqm;
    }

    public Integer getNumberOfFloors() {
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
                ", landAreaSqm=" + landAreaSqm +
                ", numberOfFloors=" + numberOfFloors +
                '}';
    }
    @Override
    public void updateFrom(BaseElement other) {
        super.updateFrom(other);
        House o = (House) other;
        this.landAreaSqm = o.landAreaSqm;
        this.numberOfFloors = o.numberOfFloors;
    }
}
