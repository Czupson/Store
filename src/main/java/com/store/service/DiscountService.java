package com.store.service;

import java.math.BigDecimal;
// SRP: handles percentage-based discount calculations
public class DiscountService {
    // KISS: applies a simple percentage discount to the total price
    public BigDecimal applyDiscount(
            BigDecimal totalPrice,
            int discountPercent) {

        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException(
                    "Discount must be between 0 and 100");
        }

        BigDecimal discount = totalPrice
                .multiply(BigDecimal.valueOf(discountPercent))
                .divide(BigDecimal.valueOf(100));

        return totalPrice.subtract(discount);
    }
}
