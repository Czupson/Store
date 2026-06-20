package com.store.service;

import com.store.domain.cart.Cart;
import com.store.domain.customer.Customer;
import com.store.domain.order.Order;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
// SRP + OCP: adds asynchronous order processing without changing OrderProcessor.
public class AsyncOrderProcessor {

    private final OrderProcessor orderProcessor;
    private final ExecutorService executorService;

    public AsyncOrderProcessor(OrderProcessor orderProcessor) {
        this.orderProcessor = orderProcessor;
        this.executorService = Executors.newFixedThreadPool(4);
    }

    public CompletableFuture<Order> createOrderAsync(
            Customer customer,
            Cart cart) {

        return CompletableFuture.supplyAsync(
                () -> orderProcessor.createOrder(
                        customer,
                        cart
                ),
                executorService
        );
    }

    public void shutdown() {
        executorService.shutdown();
    }
}