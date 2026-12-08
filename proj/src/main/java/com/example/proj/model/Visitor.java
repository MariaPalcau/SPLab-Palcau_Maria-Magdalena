package com.example.proj.model;

public interface Visitor {
    default void visit(Zone z) {}
    default void visit(Property p) {}
    default void visit(Apartment a) { visit((Property) a); }
    default void visit(House h) { visit((Property) h); }
    default void visit(Note n) {}
    default void visit(ImageProxy ip) {}
    default void visit(Image i) {}
}