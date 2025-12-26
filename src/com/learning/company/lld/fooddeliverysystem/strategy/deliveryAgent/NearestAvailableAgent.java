package com.learning.company.lld.fooddeliverysystem.strategy.deliveryAgent;

import com.learning.company.lld.fooddeliverysystem.entity.DeliveryAgent;
import com.learning.company.lld.fooddeliverysystem.order.Order;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class NearestAvailableAgent implements DeliveryAgentStrategy{
    @Override
    public Optional<DeliveryAgent> findDeliveryAgent(Order order,
                                                     List<DeliveryAgent> deliveryAgents) {
        return deliveryAgents.stream()
                .filter(DeliveryAgent::getAvailable)
                .min(Comparator.comparing(a->a.getCurrentLocation()
                        .distanceTo(order.getCustomer().getAddress())));
    }
}
