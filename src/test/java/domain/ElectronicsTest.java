package domain;

import com.store.domain.product.Electronics;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ElectronicsTest {
    @Test
    void shouldCreateElectronics() {

        Electronics electronics = Electronics.builder()
                .id("EL-001")
                .name("Keyboard")
                .price(new BigDecimal("299.99"))
                .availableQuantity(20)
                .build();

        assertEquals("EL-001", electronics.getId());
        assertEquals("Keyboard", electronics.getName());
    }
}
