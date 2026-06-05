package domain.product;

import com.store.domain.product.Smartphone;
import com.store.domain.product.SmartphoneAccessory;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SmartphoneTest {

    @Test
    void shouldCreateSmartphone() {

        Smartphone smartphone = Smartphone.builder()
                .id("SP-001")
                .name("Galaxy S25")
                .price(new BigDecimal("3999.99"))
                .availableQuantity(10)
                .color("Black")
                .batteryCapacity(5000)
                .accessories(List.of(
                        SmartphoneAccessory.CASE
                ))
                .build();

        assertEquals("Black", smartphone.getColor());
        assertEquals(5000, smartphone.getBatteryCapacity());
    }

    @Test
    void shouldThrowExceptionWhenBatteryCapacityIsInvalid() {

        assertThrows(
                IllegalArgumentException.class,
                () -> Smartphone.builder()
                        .id("SP-001")
                        .name("Galaxy S25")
                        .price(new BigDecimal("3999.99"))
                        .availableQuantity(10)
                        .color("Black")
                        .batteryCapacity(0)
                        .build()
        );
    }
}
