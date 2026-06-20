package com.store.domain.product;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
// OCP + LSP: Electronics extends Product and can be used polymorphically.
public class Electronics extends Product{
    // Builder Pattern: simplifies object creation.
    @Builder
    public Electronics(
            String id,
            String name,
            BigDecimal price,
            int availableQuantity) {
        super(id, name, price, availableQuantity);
    }
}
