package com.learning.company.lld.fooddeliverysystem.strategy.restraurant;

import com.learning.company.lld.fooddeliverysystem.entity.Restaurant;

import java.util.List;

public interface RestaurantSearchStrategy {

    public List<Restaurant> filter(List<Restaurant> restaurants);
}
