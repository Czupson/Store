package com.store.domain.product;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

@Getter
// Builder Pattern + LSP: Smartphone extends Product and supports fluent object creation.
public class Smartphone extends Product {
    private final String color;
    private final int batteryCapacity;
    // Composition: Smartphone contains a collection of accessories.
    private final List<SmartphoneAccessory> accessories;

    @Builder
    public Smartphone(
            String id,
            String name,
            BigDecimal price,
            int availableQuantity,
            String color,
            int batteryCapacity,
            List<SmartphoneAccessory> accessories){
        super(id, name, price, availableQuantity);

        validateSpecification(color, batteryCapacity);

        this.color = color;
        this.batteryCapacity = batteryCapacity;
        // Encapsulation: prevents external modification of accessories.
        this.accessories = accessories == null ? List.of() : List.copyOf(accessories);
    }
    // DRY: smartphone-specific validation is centralized in one method.
    private void validateSpecification(String color, int batteryCapacity){

        Objects.requireNonNull(color, "Color cannot be null");

        if (color.isBlank()) {
            throw new IllegalArgumentException("Color cannot be blank");
        }

        if (batteryCapacity <= 0) {
            throw new IllegalArgumentException("Battery capacity must be greater than 0");
        }
    }
}
