package com.learning.company.lld.fooddeliverysystem.entity;

import com.learning.company.lld.fooddeliverysystem.observer.OrderObserver;
import com.learning.company.lld.fooddeliverysystem.order.Order;

import java.util.UUID;

public class DeliveryAgent implements OrderObserver {
    private String id;
    private String name;
    private Boolean isAvailable;
    private Address currentLocation;


    public DeliveryAgent(String name, Address currentLocation) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.currentLocation = currentLocation;
        this.isAvailable = true;
    }

    public String getName() {
        return name;
    }

    public Boolean getAvailable() {
        return isAvailable;
    }

    public Address getCurrentLocation() {
        return currentLocation;
    }

    public void assignOrder(){
        this.isAvailable = false;
    }

    public void deliveredOrder(){
        this.isAvailable = true;
    }
    @Override
    public void onUpdate(Order order) {
        System.out.println("DeliveryAgent notified: Order "
                + order.getId() + " status = " + order.getStatus());
    }
}
