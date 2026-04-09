package com.example.coffeshopapp;

import java.io.Serializable;

public class Coffee implements Serializable {
    private String name;
    private double price;
    private int imageResId;
    private String category;

    public Coffee(String name, int imageResId, double price, String category) {
        this.name = name;
        this.imageResId = imageResId;
        this.price = price;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getCategory() {
        return category;
    }
}
