package com.restaurant.async;

import com.restaurant.model.Order;
import com.restaurant.model.OrderStatus;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class OrderProcessor {
    private static final OrderProcessor INSTANCE = new OrderProcessor();

    private final BlockingQueue<Order> queue = new LinkedBlockingQueue<>();

    private OrderProcessor() {
        Thread worker = new Thread(this::processLoop, "OrderProcessorThread");
        worker.setDaemon(true);
        worker.start();
    }

    public static OrderProcessor getInstance() {
        return INSTANCE;
    }

    public void submit(Order order) {
        queue.offer(order);
    }

    private void processLoop() {
        while (true) {
            try {
                Order order = queue.take();
                order.setStatus(OrderStatus.PROCESSING);
                Thread.sleep(5000);
                order.setStatus(OrderStatus.COMPLETED);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
