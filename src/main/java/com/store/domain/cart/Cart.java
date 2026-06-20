package com.store.domain.cart;

import lombok.Getter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Getter
// SRP: Cart is responsible only for managing cart contents and calculating cart value.
public class Cart {

    private final List<CartItem> items = new ArrayList<>();

    public void addItem(CartItem item) {
        Objects.requireNonNull(item, "Cart item cannot be null");
        items.add(item);
    }
    // Encapsulation: returns an unmodifiable view to protect cart state.
    public List<CartItem> getItems() {
        return Collections.unmodifiableList(items);
    }
    // KISS: total price is calculated directly from cart items using Stream API.
    public BigDecimal getTotalPrice() {
        return items.stream()
                .map(CartItem::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void removeItem(CartItem item) {
        items.remove(item);
    }

    public void clear() {
        items.clear();
    }
}
