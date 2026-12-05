package com.example.proj.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Property extends BaseElement {
    private String address;
    private double price;
    private int areaSqm;
    private int yearBuilt;
    private List<Utility> utilities = new ArrayList<>();
    private List<Room> rooms = new ArrayList<>();

    protected Property(String addr, double price, int area, int year){
        this.address = addr;
        this.price = price;
        this.areaSqm = area;
        this.yearBuilt = year;
    }

    public void addRoom(Room r) {
        if(!rooms.contains(r))
            rooms.add(r);
    }

    public void deleteRoom(Room r){
        rooms.remove(r);
    }

    public void addUtility(Utility u) {
        if (!utilities.contains(u))
            utilities.add(u);
    }
    public void removeUtility(Utility u) {
        utilities.remove(u);
    }

    @Override public void accept(Visitor v) {
        rooms.forEach(r -> r.accept(v));
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getAreaSqm() {
        return areaSqm;
    }

    public void setAreaSqm(int areaSqm) {
        this.areaSqm = areaSqm;
    }

    public int getYearBuilt() {
        return yearBuilt;
    }

    public void setYearBuilt(int yearBuilt) {
        this.yearBuilt = yearBuilt;
    }

    public List<Utility> getUtilities() {
        return utilities;
    }

    public void setUtilities(List<Utility> utilities) {
        this.utilities = utilities;
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public void setRooms(List<Room> rooms) {
        this.rooms = rooms;
    }
}
