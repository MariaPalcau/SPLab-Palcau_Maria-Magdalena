package com.example.proj.model;

public abstract class BaseElement implements Element {
    private long id;

    public long getId() {
        return id;
    }

    public abstract void updateFrom(BaseElement other);
}
