package repository;

import com.store.domain.cart.CartItem;
import com.store.domain.customer.Customer;
import com.store.domain.order.Order;
import com.store.domain.product.Electronics;
import com.store.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class OrderRepositoryTest {
    private OrderRepository orderRepository;

    @BeforeEach
    void setUp() {
        orderRepository = new OrderRepository();
    }

    @Test
    void shouldSaveOrder() {
        Order order = createOrder();

        orderRepository.save(order);

        assertEquals(1, orderRepository.count());
    }

    @Test
    void shouldFindOrderById() {
        Order order = createOrder();

        orderRepository.save(order);

        assertTrue(
                orderRepository.findById(order.getOrderId())
                        .isPresent()
        );
    }

    @Test
    void shouldReturnAllOrders() {
        Order order1 = createOrder();

        Order order2 = new Order(
                "ORDER-002",
                createCustomer(),
                createItems(),
                new BigDecimal("599.98"),
                LocalDateTime.now()
        );

        orderRepository.save(order1);
        orderRepository.save(order2);

        assertEquals(2, orderRepository.findAll().size());
    }

    @Test
    void shouldReturnCorrectCount() {
        orderRepository.save(createOrder());

        assertEquals(1, orderRepository.count());
    }

    @Test
    void shouldReturnEmptyOptionalWhenOrderDoesNotExist() {

        Optional<Order> result =
                orderRepository.findById("UNKNOWN");

        assertTrue(result.isEmpty());
    }

    private Order createOrder() {
        return new Order(
                "ORDER-001",
                createCustomer(),
                createItems(),
                new BigDecimal("599.98"),
                LocalDateTime.now()
        );
    }

    private Customer createCustomer() {
        return new Customer(
                "CUST-001",
                "Jan",
                "Kowalski",
                "jan@gmail.com"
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
