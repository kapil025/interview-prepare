package com.learning.company.lld.fooddeliverysystem.entity;

import java.util.HashMap;
import java.util.Map;

public class Menu {

    private Map<String, MenuItem> items = new HashMap<>();

    public void addItem(MenuItem menuItem){
        items.put(menuItem.getId(), menuItem);
    }

    public MenuItem getItem(String id){
        return items.get(id);
    }
}
