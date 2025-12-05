package com.restaurant.model;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

public class Order {
    private final long id;
    private final List<OrderItem> items;
    private final LocalDateTime createdAt;
    private volatile OrderStatus status;
    private final double totalAmount;

    public Order(long id, List<OrderItem> items, double totalAmount) {
        this.id = id;
        this.items = items;
        this.totalAmount = totalAmount;
        this.createdAt = LocalDateTime.now();
        this.status = OrderStatus.NEW;
    }

    public long getId() {
        return id;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}
