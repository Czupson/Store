package service;

import com.store.domain.cart.Cart;
import com.store.domain.customer.Customer;
import com.store.domain.order.Order;
import com.store.domain.product.Electronics;
import com.store.service.AsyncOrderProcessor;
import com.store.service.CartService;
import com.store.service.OrderProcessor;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class AsyncOrderProcessorTest {

    private AsyncOrderProcessor asyncOrderProcessor;
    private CartService cartService;

    @BeforeEach
    void setUp() {
        asyncOrderProcessor =
                new AsyncOrderProcessor(
                        new OrderProcessor()
                );

        cartService = new CartService();
    }

    @AfterEach
    void tearDown() {
        asyncOrderProcessor.shutdown();
    }

    @Test
    void shouldCreateOrderAsync() {

        CompletableFuture<Order> future =
                asyncOrderProcessor.createOrderAsync(
                        createCustomer(),
                        createCart()
                );

        Order order = future.join();

        assertNotNull(order);
        assertNotNull(order.getOrderId());
    }

    @Test
    void shouldProcessMultipleOrdersConcurrently() {

        CompletableFuture<Order> order1 =
                asyncOrderProcessor.createOrderAsync(
                        createCustomer(),
                        createCart()
                );

        CompletableFuture<Order> order2 =
                asyncOrderProcessor.createOrderAsync(
                        createCustomer(),
                        createCart()
                );

        CompletableFuture.allOf(
                order1,
                order2
        ).join();

        assertNotNull(order1.join());
        assertNotNull(order2.join());
    }

    private Customer createCustomer() {
        return new Customer(
                "CUST-001",
                "Jan",
                "Kowalski",
                "jan@gmail.com"
        );
    }

    private Cart createCart() {

        Cart cart = new Cart();

        Electronics keyboard = Electronics.builder()
                .id("EL-001")
                .name("Keyboard")
                .price(new BigDecimal("299.99"))
                .availableQuantity(20)
                .build();

        cartService.addProductToCart(
                cart,
                keyboard,
                2
        );

        return cart;
    }
}