package com.example.proj.model;

public class ImageProxy extends BaseElement {
    private String url;
    private Image realImage;

    public ImageProxy(String url) {
        this.url = url;
    }

    public Image loadImage() {
        if (realImage == null) {
            realImage = new Image(url);
        }
        return realImage;
    }

    @Override
    public void accept(Visitor v) {
        v.visit(this);
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public boolean isLoaded() {
        return realImage != null;
    }

    @Override
    public String toString() {
        return "ImageProxy{" +
                "url='" + url + '\'' +
                ", realImage=" + realImage +
                '}';
    }

    @Override
    public void updateFrom(BaseElement other) {
        this.url = ((ImageProxy) other).url;
        this.realImage = null;
    }
}