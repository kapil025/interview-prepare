package com.learning.company.lld.fooddeliverysystem.observer;

import com.learning.company.lld.fooddeliverysystem.order.Order;

public interface OrderObserver {

 public void onUpdate(Order order);
}
