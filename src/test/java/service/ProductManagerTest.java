package service;

import com.store.domain.product.Product;
import com.store.repository.ProductRepository;
import com.store.service.ProductManager;
import com.store.domain.product.Computer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ProductManagerTest {
    private ProductRepository repository;
    private ProductManager productManager;

    @BeforeEach
    void setUp() {
        repository = new ProductRepository();
        productManager = new ProductManager(repository);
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

    @Test
    void shouldAddProduct() {
        Computer computer = createComputer();

        productManager.addProduct(computer);

        assertEquals(1, productManager.getAllProducts().size());
    }

    @Test
    void shouldGetProductById() {
        Computer computer = createComputer();

        productManager.addProduct(computer);

        Product result = productManager.getProduct("PC-001");

        assertEquals(computer.getId(), result.getId());
    }

    @Test
    void shouldRemoveProduct() {
        Computer computer = createComputer();

        productManager.addProduct(computer);

        productManager.removeProduct("PC-001");

        assertTrue(productManager.getAllProducts().isEmpty());
    }

    @Test
    void shouldUpdateProduct() {

        Computer original = createComputer();

        productManager.addProduct(original);

        Computer updated = Computer.builder()
                .id("PC-001")
                .name("Updated Gaming PC")
                .price(new BigDecimal("5999.99"))
                .availableQuantity(5)
                .processor("Intel i9")
                .ram(64)
                .disk(2000)
                .graphicCard("RTX 5080")
                .powerSupply("1000W")
                .build();

        productManager.updateProduct(updated);

        Product result = productManager.getProduct("PC-001");

        assertEquals("Updated Gaming PC", result.getName());
    }

    @Test
    void shouldThrowExceptionWhenProductNotFound() {

        assertThrows(
                IllegalArgumentException.class,
                () -> productManager.getProduct("UNKNOWN")
        );
    }

    @Test
    void shouldThrowExceptionWhenUpdatingNonExistingProduct() {

        Computer computer = createComputer();

        assertThrows(
                IllegalArgumentException.class,
                () -> productManager.updateProduct(computer)
        );
    }
}
