package com.learning.company.lld.fooddeliverysystem.order;

import com.learning.company.lld.fooddeliverysystem.entity.Customer;
import com.learning.company.lld.fooddeliverysystem.entity.DeliveryAgent;
import com.learning.company.lld.fooddeliverysystem.entity.Restaurant;
import com.learning.company.lld.fooddeliverysystem.enums.OrderStatus;
import com.learning.company.lld.fooddeliverysystem.observer.OrderObserver;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private String id;
    private OrderStatus orderStatus;

    private Restaurant restaurant;
    private Customer customer;

    private DeliveryAgent deliveryAgent;
    private final List<OrderObserver> observers = new ArrayList<>();


    public Order(String id, Restaurant restaurant, Customer customer) {
        this.id = id;
        this.restaurant = restaurant;
        this.customer = customer;
        this.orderStatus = OrderStatus.PENDING;
    }

    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers() {
        observers.forEach(o -> o.onUpdate(this));
    }

    public void updateStatus(OrderStatus status) {
        this.orderStatus = status;
        notifyObservers();
    }

    public void assignDeliveryAgent(DeliveryAgent agent) {
        this.deliveryAgent = agent;
        notifyObservers();
    }

    public OrderStatus getStatus() {
        return orderStatus;
    }

    public String getId() {
        return id;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public Customer getCustomer() {
        return customer;
    }

    public DeliveryAgent getDeliveryAgent() {
        return deliveryAgent;
    }
}
