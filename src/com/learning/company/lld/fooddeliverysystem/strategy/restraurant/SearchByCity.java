package com.learning.company.lld.fooddeliverysystem.strategy.restraurant;

import com.learning.company.lld.fooddeliverysystem.entity.Restaurant;

import java.util.List;
import java.util.stream.Collectors;

public class SearchByCity implements RestaurantSearchStrategy{
    private String city;

    public SearchByCity(String city){
        this.city = city;
    }

    @Override
    public List<Restaurant> filter(List<Restaurant> restaurants) {

        return restaurants.stream().
                filter(rest -> city.equals(rest.getAddress().getCity()))
                .collect(Collectors.toList());
    }
}
