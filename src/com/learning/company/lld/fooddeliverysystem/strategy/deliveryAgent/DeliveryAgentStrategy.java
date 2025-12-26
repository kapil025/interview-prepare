package com.learning.company.lld.fooddeliverysystem.strategy.deliveryAgent;

import com.learning.company.lld.fooddeliverysystem.entity.DeliveryAgent;
import com.learning.company.lld.fooddeliverysystem.order.Order;

import java.util.List;
import java.util.Optional;

public interface DeliveryAgentStrategy {

    public Optional<DeliveryAgent> findDeliveryAgent(Order order,
                                                     List<DeliveryAgent> deliveryAgents);
}
