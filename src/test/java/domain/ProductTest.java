package domain;

import com.store.domain.product.Electronics;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ProductTest {
    @Test
    void shouldIncreaseAvailableQuantity() {

        Electronics electronics = Electronics.builder()
                .id("EL-001")
                .name("Keyboard")
                .price(new BigDecimal("299.99"))
                .availableQuantity(10)
                .build();

        electronics.addStock(5);

        assertEquals(15, electronics.getAvailableQuantity());
    }

    @Test
    void shouldDecreaseAvailableQuantity() {

        Electronics electronics = Electronics.builder()
                .id("EL-001")
                .name("Keyboard")
                .price(new BigDecimal("299.99"))
                .availableQuantity(10)
                .build();

        electronics.removeStock(4);

        assertEquals(6, electronics.getAvailableQuantity());
    }

    @Test
    void shouldThrowExceptionWhenRemovingTooManyProducts() {

        Electronics electronics = Electronics.builder()
                .id("EL-001")
                .name("Keyboard")
                .price(new BigDecimal("299.99"))
                .availableQuantity(10)
                .build();

        assertThrows(
                IllegalArgumentException.class,
                () -> electronics.removeStock(11)
        );
    }
}
