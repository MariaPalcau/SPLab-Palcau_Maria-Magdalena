package com.example.proj.model;

import java.util.ArrayList;
import java.util.List;

public class Zone extends BaseElement {
    private String name;
    private String description;
    private List<BaseElement> elements = new ArrayList<>();

    public Zone(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public void addElement(BaseElement e) {
        elements.add(e);
    }

    public void removeElement(BaseElement e) {
        elements.remove(e);
    }

    @Override
    public void accept(Visitor v) {
        v.visit(this);
        for (BaseElement e : elements) {
            e.accept(v);
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<BaseElement> getElements() {
        return elements;
    }

    @Override
    public void updateFrom(BaseElement other) {
        Zone o = (Zone) other;
        this.name = o.name;
        this.description = o.description;
    }
}