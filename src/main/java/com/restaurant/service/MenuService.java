package com.restaurant.service;

import com.restaurant.model.FoodItem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MenuService {
    private static final List<FoodItem> MENU_ITEMS = new ArrayList<>();

    static {
        MENU_ITEMS.add(new FoodItem("1", "Margherita Pizza", "Classic cheese pizza with fresh basil", 100.0));
        MENU_ITEMS.add(new FoodItem("2", "Veggie Burger", "Grilled veggie patty with lettuce and tomato", 80.0));
        MENU_ITEMS.add(new FoodItem("3", "Pasta Alfredo", "Creamy Alfredo sauce with fettuccine", 60.0));
        MENU_ITEMS.add(new FoodItem("4", "French Fries", "Crispy golden fries", 70.0));
        MENU_ITEMS.add(new FoodItem("5", "Cold Coffee", "Chilled coffee with ice cream", 70.0));
    }

    public List<FoodItem> getAllItems() {
        return Collections.unmodifiableList(MENU_ITEMS);
    }

    public FoodItem getById(String id) {
        for (FoodItem item : MENU_ITEMS) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        return null;
    }
}
