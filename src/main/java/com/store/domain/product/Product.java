package com.store.domain.product;

import lombok.Getter;

import java.math.BigDecimal;
import java.util.Objects;

@Getter
public abstract class Product {

    private final String id;
    private final String name;
    private final BigDecimal price;
    private int availableQuantity;

    protected Product(String id,
                      String name,
                      BigDecimal price,
                      int availableQuantity) {

        validateProductData(id, name, price, availableQuantity);

        this.id = id;
        this.name = name;
        this.price = price;
        this.availableQuantity = availableQuantity;
    }

    public void addStock(int quantity) {
        validatePositiveQuantity(quantity);
        availableQuantity += quantity;
    }

    public void removeStock(int quantity) {
        validatePositiveQuantity(quantity);

        if (availableQuantity < quantity) {
            throw new IllegalArgumentException(
                    "Cannot remove more products than available in stock.");
        }

        availableQuantity -= quantity;
    }

    private void validateProductData(String id,
                                     String name,
                                     BigDecimal price,
                                     int availableQuantity) {

        Objects.requireNonNull(id, "Product id cannot be null");
        Objects.requireNonNull(price, "Product price cannot be null");

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Product name cannot be empty.");
        }

        if (price.signum() < 0) {
            throw new IllegalArgumentException(
                    "Product price cannot be negative.");
        }

        if (availableQuantity < 0) {
            throw new IllegalArgumentException(
                    "Available quantity cannot be negative.");
        }
    }

    private void validatePositiveQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero.");
        }
    }
}