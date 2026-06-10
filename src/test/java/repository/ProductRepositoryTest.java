package repository;

import com.store.domain.product.Computer;
import com.store.domain.product.Product;
import com.store.repository.ProductRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class ProductRepositoryTest {

    @Test
    void shouldSaveProduct() {
        ProductRepository repository = new ProductRepository();

        Computer computer = createComputer();

        repository.save(computer);

        assertEquals(1, repository.count());
    }

    @Test
    void shouldFindProductById() {
        ProductRepository repository = new ProductRepository();

        Computer computer = createComputer();

        repository.save(computer);

        Optional<Product> result =
                repository.findById(computer.getId());

        assertTrue(result.isPresent());
    }

    @Test
    void shouldDeleteProductById() {
        ProductRepository repository = new ProductRepository();

        Computer computer = createComputer();

        repository.save(computer);

        repository.deleteById(computer.getId());

        assertFalse(repository.existsById(computer.getId()));
    }

    @Test
    void shouldThrowExceptionWhenProductAlreadyExists() {
        ProductRepository repository = new ProductRepository();

        Computer computer = createComputer();

        repository.save(computer);

        assertThrows(
                IllegalArgumentException.class,
                () -> repository.save(computer)
        );
    }

    private Computer createComputer() {
        return Computer.builder()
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
    }
}
