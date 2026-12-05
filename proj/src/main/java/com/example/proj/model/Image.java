package com.example.proj.model;
import java.util.concurrent.TimeUnit;

public class Image extends BaseElement{
    private String url;

    public Image(String url){
        this.url = url;
        try {
            TimeUnit.SECONDS.sleep(5);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void accept(Visitor v) {
        v.visit(this);
    }

}
