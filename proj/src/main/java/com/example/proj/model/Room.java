package com.example.proj.model;

import java.util.ArrayList;
import java.util.List;

public class Room extends BaseElement {
    private String name;
    private List<BaseElement> items = new ArrayList<>();

    public Room(String name) {
        this.name = name;
    }

    public void addItem(BaseElement e) {
        if(!items.contains(e))
            items.add(e);
    }

    public void deleteItem(BaseElement e) {
        items.remove(e);
    }

    @Override public void accept(Visitor v) {
        v.visit(this);
        items.forEach(i -> i.accept(v));
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<BaseElement> getItems() {
        return items;
    }

    public void setItems(List<BaseElement> items) {
        this.items = items;
    }

    @Override
    public String toString() {
        return "Room{" +
                "name='" + name + '\'' +
                ", items=" + items +
                '}';
    }
}
