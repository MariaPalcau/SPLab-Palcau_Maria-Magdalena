package com.example.book.model;

public class AlignCenter implements AlignStrategy {
    @Override
    public void render(Paragraph p){
        System.out.println("    " + p.getText());
    }
}
