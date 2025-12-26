package com.learning.company.lld.fooddeliverysystem;

import com.learning.company.lld.fooddeliverysystem.entity.Customer;
import com.learning.company.lld.fooddeliverysystem.entity.DeliveryAgent;
import com.learning.company.lld.fooddeliverysystem.entity.Restaurant;
import com.learning.company.lld.fooddeliverysystem.enums.OrderStatus;
import com.learning.company.lld.fooddeliverysystem.order.Order;
import com.learning.company.lld.fooddeliverysystem.strategy.deliveryAgent.DeliveryAgentStrategy;
import com.learning.company.lld.fooddeliverysystem.strategy.deliveryAgent.NearestAvailableAgent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FoodDeliverySystem {
    private static final FoodDeliverySystem INSTANCE
            = new FoodDeliverySystem();

    private Map<String, Customer> customers = new HashMap<>();
    private Map<String, Restaurant> restaurants = new HashMap<>();
    private List<DeliveryAgent> deliveryAgents = new ArrayList<>();
    private DeliveryAgentStrategy deliveryAgentStrategy =
            new NearestAvailableAgent();


    private FoodDeliverySystem(){

    }

    public static FoodDeliverySystem getInstance(){
        return INSTANCE;
    }

    public void registerCustomer(Customer customer){
        customers.put(customer.getId(), customer);
    }

    public void registerRestaurant(Restaurant restaurant){
        restaurants.put(restaurant.getId(), restaurant);
    }

    public void registerDeliveryAgent(DeliveryAgent deliveryAgent){
        deliveryAgents.add(deliveryAgent);
    }

    public Order placeOrder(String orderId, Customer customer, Restaurant restaurant){
        Order order = new Order(orderId,restaurant, customer);
        order.addObserver(customer);
        order.addObserver(restaurant);

        deliveryAgentStrategy.findDeliveryAgent(order, deliveryAgents)
                .ifPresent(deliveryAgent -> {
                    deliveryAgent.assignOrder();
                    order.assignDeliveryAgent(deliveryAgent);
                    order.addObserver(deliveryAgent);
                });
        order.updateStatus(OrderStatus.CONFIRMED);
        return order;
    }
}
