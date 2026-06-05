package domain.product;

import com.store.domain.product.Computer;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ComputerTest {

    @Test
    void shouldCreateComputer() {
        Computer computer = Computer.builder()
                .id("PC-001")
                .name("Gaming PC")
                .price(new BigDecimal("4999.99"))
                .availableQuantity(10)
                .processor("Intel i7")
                .ram(32)
                .disk(1000)
                .graphicCard("RTX 4070")
                .powerSupply("750W")
                .build();

        assertEquals("PC-001", computer.getId());
        assertEquals("Gaming PC", computer.getName());
        assertEquals(32, computer.getRam());
    }

    @Test
    void shouldThrowExceptionWhenRamIsInvalid() {

        assertThrows(
                IllegalArgumentException.class,
                () -> Computer.builder()
                        .id("PC-001")
                        .name("Gaming PC")
                        .price(new BigDecimal("4999.99"))
                        .availableQuantity(10)
                        .processor("Intel i7")
                        .ram(0)
                        .disk(1000)
                        .graphicCard("RTX 4070")
                        .powerSupply("750W")
                        .build()
        );
    }

    @Test
    void shouldThrowExceptionWhenDiskSizeIsInvalid() {

        assertThrows(
                IllegalArgumentException.class,
                () -> Computer.builder()
                        .id("PC-001")
                        .name("Gaming PC")
                        .price(new BigDecimal("4999.99"))
                        .availableQuantity(10)
                        .processor("Intel i7")
                        .ram(32)
                        .disk(-1)
                        .graphicCard("RTX 4070")
                        .powerSupply("750W")
                        .build()
        );
    }
}
