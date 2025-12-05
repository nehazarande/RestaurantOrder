package com.restaurant.service;

import com.restaurant.async.OrderProcessor;
import com.restaurant.model.FoodItem;
import com.restaurant.model.Order;
import com.restaurant.model.OrderItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class OrderService {
    private static final OrderService INSTANCE = new OrderService();

    private final MenuService menuService = new MenuService();
    private final Map<Long, Order> orders = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1000);

    private OrderService() {
    }

    public static OrderService getInstance() {
        return INSTANCE;
    }

    public Order placeOrder(Map<String, String[]> parameterMap) {
        List<OrderItem> items = new ArrayList<>();
        double total = 0.0;

        for (FoodItem foodItem : menuService.getAllItems()) {
            String paramName = "qty_" + foodItem.getId();
            String[] values = parameterMap.get(paramName);
            if (values == null || values.length == 0) {
                continue;
            }
            String raw = values[0];
            if (raw == null || raw.trim().isEmpty()) {
                continue;
            }
            int quantity;
            try {
                quantity = Integer.parseInt(raw);
            } catch (NumberFormatException e) {
                continue;
            }
            if (quantity <= 0) {
                continue;
            }
            OrderItem orderItem = new OrderItem(foodItem, quantity);
            items.add(orderItem);
            total += orderItem.getLineTotal();
        }

        if (items.isEmpty()) {
            return null;
        }

        long id = idGenerator.getAndIncrement();
        Order order = new Order(id, items, total);
        orders.put(id, order);
        OrderProcessor.getInstance().submit(order);
        return order;
    }

    public Order getOrder(long id) {
        return orders.get(id);
    }

    public MenuService getMenuService() {
        return menuService;
    }
}
