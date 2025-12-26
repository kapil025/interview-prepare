package com.learning.company.lld.fooddeliverysystem.entity;

import com.learning.company.lld.fooddeliverysystem.observer.OrderObserver;
import com.learning.company.lld.fooddeliverysystem.order.Order;

import java.util.ArrayList;
import java.util.List;

public class Customer extends User implements OrderObserver {
    private Address address;
    private final List<Order> orderHistory = new ArrayList<>();

    public Customer(String id, String name, String phone, Address address) {
        super(name, phone);
        this.address = address;
        this.id = id;
    }

    public Address getAddress() {
        return address;
    }

    @Override
    public void onUpdate(Order order) {

        System.out.println("Customer notified: Order "
                + order.getId() + " status = " + order.getStatus());    }
}
