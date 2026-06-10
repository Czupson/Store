package com.store.service;

import com.store.domain.cart.Cart;
import com.store.domain.cart.CartItem;
import com.store.domain.customer.Customer;
import com.store.domain.order.Order;
import com.store.exception.EmptyCartException;
import com.store.exception.ProductNotAvailableException;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.UUID;

public class OrderProcessor {

    private static final ZoneId STORE_ZONE =
            ZoneId.of("Europe/Warsaw");

    public Order createOrder(
            Customer customer,
            Cart cart) {

        if (cart.isEmpty()) {
            throw new EmptyCartException(
                    "Cannot create order from empty cart"
            );
        }

        validateStockAvailability(cart);

        Order order = new Order(
                generateOrderId(),
                customer,
                cart.getItems(),
                cart.getTotalPrice(),
                ZonedDateTime.now(STORE_ZONE)
                        .toLocalDateTime()
        );

        updateStock(cart);

        cart.clear();

        return order;
    }

    public String generateInvoice(Order order) {

        StringBuilder invoice = new StringBuilder();

        invoice.append("Invoice\n");
        invoice.append("Order ID: ")
                .append(order.getOrderId())
                .append("\n");

        invoice.append("Customer: ")
                .append(order.getCustomer().getFirstName())
                .append(" ")
                .append(order.getCustomer().getLastName())
                .append("\n\n");

        invoice.append("Items:\n");

        for (CartItem item : order.getItems()) {
            invoice.append(item.getProduct().getName())
                    .append(" x")
                    .append(item.getQuantity())
                    .append("\n");
        }

        invoice.append("\nTotal: ")
                .append(order.getTotalPrice());

        return invoice.toString();
    }

    private void updateStock(Cart cart) {

        for (CartItem item : cart.getItems()) {
            item.getProduct()
                    .removeStock(item.getQuantity());
        }
    }

    private String generateOrderId() {
        return "ORDER-" + UUID.randomUUID();
    }

    private void validateStockAvailability(Cart cart) {

        for (CartItem item : cart.getItems()) {

            if (item.getQuantity()
                    > item.getProduct().getAvailableQuantity()) {

                throw new ProductNotAvailableException(
                        "Not enough stock for product: "
                                + item.getProduct().getName()
                );
            }
        }
    }
}
