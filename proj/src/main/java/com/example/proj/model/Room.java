package com.example.proj.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
public class Room extends BaseElement {
    private String name;
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "room_id")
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

    @Override
    public String toString() {
        return "Room{" +
                "name='" + name + '\'' +
                ", items=" + items +
                '}';
    }
}
