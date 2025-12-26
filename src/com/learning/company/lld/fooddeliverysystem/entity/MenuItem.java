package com.learning.company.lld.fooddeliverysystem.entity;

import java.util.UUID;

public class MenuItem {

    private final String id;
    private final String name;
    private double price;
    private boolean isAvailable;

    public MenuItem(String name, double price) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.price = price;
        this.isAvailable = true;
    }

    public String getId() {
        return id;
    }

    public double getPrice() {
        return price;
    }

    public void updatePrice(double price){
        this.price = price;
    }
}
