package com.example.rentroom.model;

public class Banner {
    private String img;

    @Override
    public String toString() {
        return "Banner{" +
                "image='" + img + '\'' +
                '}';
    }

    public Banner() {

    }

    public Banner(String img) {
        this.img = img;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }
}
