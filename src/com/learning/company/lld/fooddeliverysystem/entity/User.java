package com.learning.company.lld.fooddeliverysystem.entity;

import com.learning.company.lld.fooddeliverysystem.observer.OrderObserver;
import com.learning.company.lld.fooddeliverysystem.order.Order;

import java.util.UUID;

public abstract class User implements OrderObserver {
    protected String id;
    protected String name;
    protected String phone;

    public User(String name, String phone) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.phone = phone;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

}
