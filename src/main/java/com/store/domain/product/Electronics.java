package com.store.domain.product;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class Electronics extends Product{
    @Builder
    public Electronics(
            String id,
            String name,
            BigDecimal price,
            int availableQuantity) {
        super(id, name, price, availableQuantity);
    }
}
