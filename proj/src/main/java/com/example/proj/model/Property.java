package com.example.proj.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
public abstract class Property extends BaseElement {
    private String address;
    private Double price;
    private Integer areaSqm;
    private Integer yearBuilt;
    @ElementCollection(targetClass = Utility.class)
    @CollectionTable(name = "property_utilities", joinColumns = @JoinColumn(name = "property_id"))
    @Column(name = "utility")
    @Enumerated(EnumType.STRING)
    private List<Utility> utilities = new ArrayList<>();
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "property_id")
    private List<BaseElement> items = new ArrayList<>();

    protected Property(String addr, double price, int area, int year){
        this.address = addr;
        this.price = price;
        this.areaSqm = area;
        this.yearBuilt = year;
    }

    public void addRoom(Room r) {
        addItem(r);
    }

    public void deleteRoom(Room r){
        deleteItem(r);
    }

    public void addUtility(Utility u) {
        if (!utilities.contains(u))
            utilities.add(u);
    }
    public void removeUtility(Utility u) {
        utilities.remove(u);
    }

    @Override public void accept(Visitor v) {
        items.forEach(i -> i.accept(v));
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Integer getAreaSqm() {
        return areaSqm;
    }

    public void setAreaSqm(int areaSqm) {
        this.areaSqm = areaSqm;
    }

    public Integer getYearBuilt() {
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

    @JsonIgnore
    public List<Room> getRooms() {
        List<Room> roomList = new ArrayList<>();
        for (BaseElement i: items){
            if(i instanceof Room){
                roomList.add((Room) i);
            }
        }
        return roomList;
    }

    public List<BaseElement> getItems() {
        return items;
    }

    public void addItem(BaseElement e) {
        if (e instanceof Property || e instanceof Zone) {
            throw new IllegalArgumentException("A property cannot contain another property");
        }
        items.add(e);
    }

    public void deleteItem(BaseElement e) { items.remove(e); }
}
