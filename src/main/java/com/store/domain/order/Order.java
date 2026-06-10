package com.store.domain.order;

import com.store.domain.cart.CartItem;
import com.store.domain.customer.Customer;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Getter
public class Order {
    private final String orderId;
    private final Customer customer;
    private final List<CartItem> items;
    private final BigDecimal totalPrice;
    private final LocalDateTime orderDate;

    public Order(
            String orderId,
            Customer customer,
            List<CartItem> items,
            BigDecimal totalPrice,
            LocalDateTime orderDate) {

        this.orderId = Objects.requireNonNull(
                orderId,
                "Order id cannot be null"
        );

        this.customer = Objects.requireNonNull(
                customer,
                "Customer cannot be null"
        );

        this.items = List.copyOf(
                Objects.requireNonNull(
                        items,
                        "Items cannot be null"
                )
        );

        this.totalPrice = Objects.requireNonNull(
                totalPrice,
                "Total price cannot be null"
        );

        this.orderDate = Objects.requireNonNull(
                orderDate,
                "Order date cannot be null"
        );

        if (items.isEmpty()) {
            throw new IllegalArgumentException(
                    "Order must contain at least one item");
        }

        if (totalPrice.signum() < 0) {
            throw new IllegalArgumentException(
                    "Total price cannot be negative"
            );
        }
    }
}
