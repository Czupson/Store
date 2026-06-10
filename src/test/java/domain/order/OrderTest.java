package domain.order;

import com.store.domain.cart.CartItem;
import com.store.domain.customer.Customer;
import com.store.domain.order.Order;
import com.store.domain.product.Electronics;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void shouldCreateOrder() {

        Order order = new Order(
                "ORDER-001",
                createCustomer(),
                createItems(),
                new BigDecimal("599.98"),
                LocalDateTime.now()
        );

        assertEquals("ORDER-001", order.getOrderId());
        assertEquals(1, order.getItems().size());
        assertEquals(
                new BigDecimal("599.98"),
                order.getTotalPrice()
        );
    }

    @Test
    void shouldThrowExceptionWhenCustomerIsNull() {

        assertThrows(
                NullPointerException.class,
                () -> new Order(
                        "ORDER-001",
                        null,
                        createItems(),
                        new BigDecimal("599.98"),
                        LocalDateTime.now()
                )
        );
    }

    @Test
    void shouldThrowExceptionWhenItemsAreEmpty() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Order(
                        "ORDER-001",
                        createCustomer(),
                        List.of(),
                        BigDecimal.ZERO,
                        LocalDateTime.now()
                )
        );
    }

    @Test
    void shouldThrowExceptionWhenOrderIdIsNull() {

        assertThrows(
                NullPointerException.class,
                () -> new Order(
                        null,
                        createCustomer(),
                        createItems(),
                        new BigDecimal("599.98"),
                        LocalDateTime.now()
                )
        );
    }

    @Test
    void shouldThrowExceptionWhenTotalPriceIsNegative() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Order(
                        "ORDER-001",
                        createCustomer(),
                        createItems(),
                        new BigDecimal("-1"),
                        LocalDateTime.now()
                )
        );
    }

    private Customer createCustomer() {
        return new Customer(
                "CUST-001",
                "Jan",
                "Kowalski",
                "jan.kowalski@gmail.com"
        );
    }

    private List<CartItem> createItems() {

        Electronics keyboard = Electronics.builder()
                .id("EL-001")
                .name("Keyboard")
                .price(new BigDecimal("299.99"))
                .availableQuantity(20)
                .build();

        return List.of(
                new CartItem(keyboard, 2)
        );
    }
}