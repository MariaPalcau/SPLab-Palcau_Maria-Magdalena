package com.example.proj.model;

public class BaseElement implements Element {
    private long id;

    @Override
    public void accept(Visitor v) {
       v.visit(this);
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}
