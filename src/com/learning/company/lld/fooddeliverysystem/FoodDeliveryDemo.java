package com.learning.company.lld.fooddeliverysystem;

import com.learning.company.lld.fooddeliverysystem.entity.Address;
import com.learning.company.lld.fooddeliverysystem.entity.Customer;
import com.learning.company.lld.fooddeliverysystem.entity.DeliveryAgent;
import com.learning.company.lld.fooddeliverysystem.entity.Restaurant;
import com.learning.company.lld.fooddeliverysystem.enums.OrderStatus;
import com.learning.company.lld.fooddeliverysystem.order.Order;

public class FoodDeliveryDemo {

    public static void main(String[] args) {
        FoodDeliverySystem service =
                FoodDeliverySystem.getInstance();

        Address addr = new Address(
                "Street1", "Delhi", "110001", 28.6, 77.2);

        Customer customer =
                new Customer("C1", "Kapil", "999999", addr);

        Restaurant restaurant =
                new Restaurant("R1", "FoodHub", addr);

        DeliveryAgent agent =
                new DeliveryAgent("D1", addr);

        service.registerCustomer(customer);
        service.registerRestaurant(restaurant);
        service.registerDeliveryAgent(agent);

        Order order =
                service.placeOrder("O1", customer, restaurant);

        order.updateStatus(OrderStatus.OUT_FOR_DELIVERY);
        order.updateStatus(OrderStatus.DELIVERED);
    }
}
