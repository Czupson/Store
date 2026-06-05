package com.store.domain.cart;

import com.store.domain.product.Product;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.Objects;

@Getter
public class CartItem {

    private final Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = Objects.requireNonNull(product, "Product must not be null");

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        this.quantity = quantity;
    }

    public void increaseQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }
        quantity += amount;
    }

    public void decreaseQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        if (amount > quantity) {
            throw new IllegalArgumentException("Cannot remove more items than exist in cart");
        }
        quantity -= amount;
    }

    public BigDecimal getTotalPrice() {
        return product.getPrice()
                .multiply(BigDecimal.valueOf(quantity));
    }
}
