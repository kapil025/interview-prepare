package com.learning.company.lld.fooddeliverysystem.entity;

import com.learning.company.lld.fooddeliverysystem.observer.OrderObserver;
import com.learning.company.lld.fooddeliverysystem.order.Order;

import java.util.UUID;

public class Restaurant implements OrderObserver {

    private String id;
    private String name;
    private Address address;
    private Menu menu;

    public Restaurant(String id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {
        return address;
    }

    public Menu getMenu() {
        return menu;
    }

    @Override
    public void onUpdate(Order order) {
        System.out.println("Restaurant notified: Order "
                + order.getId() + " status = " + order.getStatus());
    }
}
