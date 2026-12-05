package com.example.proj.model;

public interface Visitor {
    default void visit(Property p){}
    default void visit(Apartment a) { visit((Property) a); }
    default void visit(House h) { visit((Property) h); }
    default void visit(Room r){}
    default void visit(Note n){}
    default void visit(ImageProxy ip){}
    default void visit(Image i){}
    default void visit(BaseElement be){}
}
