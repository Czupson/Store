package service;

import com.store.service.DiscountService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DiscountServiceTest {

    private DiscountService discountService;

    @BeforeEach
    void setUp() {
        discountService = new DiscountService();
    }

    @Test
    void shouldApplyDiscount() {

        BigDecimal result = discountService.applyDiscount(
                new BigDecimal("1000"),
                10
        );

        assertEquals(
                new BigDecimal("900"),
                result
        );
    }

    @Test
    void shouldApplyZeroDiscount() {

        BigDecimal result = discountService.applyDiscount(
                new BigDecimal("1000"),
                0
        );

        assertEquals(
                new BigDecimal("1000"),
                result
        );
    }

    @Test
    void shouldApplyFullDiscount() {

        BigDecimal result = discountService.applyDiscount(
                new BigDecimal("1000"),
                100
        );

        assertEquals(
                BigDecimal.ZERO,
                result
        );
    }

    @Test
    void shouldThrowExceptionWhenDiscountIsNegative() {

        assertThrows(
                IllegalArgumentException.class,
                () -> discountService.applyDiscount(
                        new BigDecimal("1000"),
                        -10
                )
        );
    }

    @Test
    void shouldThrowExceptionWhenDiscountExceedsOneHundred() {

        assertThrows(
                IllegalArgumentException.class,
                () -> discountService.applyDiscount(
                        new BigDecimal("1000"),
                        101
                )
        );
    }
}
