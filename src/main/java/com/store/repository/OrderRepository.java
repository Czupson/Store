package com.store.repository;

import com.store.domain.order.Order;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class OrderRepository {

    private final List<Order> orders = new ArrayList<>();

    public void save(Order order) {
        Objects.requireNonNull(order, "Order cannot be null");

        orders.add(order);
    }

    public List<Order> findAll() {
        return List.copyOf(orders);
    }

    public Optional<Order> findById(String orderId) {
        Objects.requireNonNull(orderId, "OrderId cannot be null");

        return orders.stream()
                .filter(order ->
                        order.getOrderId().equals(orderId))
                .findFirst();
    }

    public int count() {
        return orders.size();
    }
}
