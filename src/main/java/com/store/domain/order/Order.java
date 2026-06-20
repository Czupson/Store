package com.store.domain.order;

import com.store.domain.cart.CartItem;
import com.store.domain.customer.Customer;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Getter
// SRP: Order stores order details and guarantees a valid order state.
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
        // SRP: Order stores order details and guarantees a valid order state.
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
        // Business rule: an order must contain at least one item.
        if (items.isEmpty()) {
            throw new IllegalArgumentException(
                    "Order must contain at least one item");
        }
        // Business rule: total order value cannot be negative.
        if (totalPrice.signum() < 0) {
            throw new IllegalArgumentException(
                    "Total price cannot be negative"
            );
        }
    }
}
