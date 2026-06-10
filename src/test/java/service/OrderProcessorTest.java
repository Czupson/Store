package service;

import com.store.domain.cart.Cart;
import com.store.domain.customer.Customer;
import com.store.domain.order.Order;
import com.store.domain.product.Electronics;
import com.store.exception.ProductNotAvailableException;
import com.store.service.CartService;
import com.store.service.OrderProcessor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class OrderProcessorTest {
    private OrderProcessor orderProcessor;
    private CartService cartService;

    @BeforeEach
    void setUp() {
        orderProcessor = new OrderProcessor();
        cartService = new CartService();
    }

    @Test
    void shouldCreateOrder() {
        Customer customer = createCustomer();
        Cart cart = createCart();

        Order order = orderProcessor.createOrder(customer, cart);

        assertNotNull(order);
        assertEquals(customer, order.getCustomer());
        assertEquals(1, order.getItems().size());
    }

    @Test
    void shouldClearCartAfterCreatingOrder() {
        Customer customer = createCustomer();
        Cart cart = createCart();

        orderProcessor.createOrder(customer, cart);

        assertTrue(cart.isEmpty());
    }

    @Test
    void shouldDecreaseProductStockAfterOrder() {
        Electronics keyboard = createKeyboard();

        Cart cart = new Cart();

        cartService.addProductToCart(
                cart,
                keyboard,
                2);

        orderProcessor.createOrder(
                createCustomer(),
                cart);

        assertEquals(18,
                keyboard.getAvailableQuantity());

    }

    @Test
    void shouldThrowExceptionWhenCartIsEmpty() {
        Cart emptyCart = new Cart();

        assertThrows(
                RuntimeException.class,
                () -> orderProcessor.createOrder(
                        createCustomer(),
                        emptyCart
                )
        );
    }

    @Test
    void shouldGenerateInvoice() {
        Order order = orderProcessor.createOrder(
                createCustomer(),
                createCart()
        );

        String invoice =
                orderProcessor.generateInvoice(order);

        assertNotNull(invoice);

        assertTrue(
                invoice.contains(order.getOrderId())
        );

        assertTrue(
                invoice.contains(
                        order.getCustomer()
                                .getFirstName()
                )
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

    private Electronics createKeyboard() {
        return Electronics.builder()
                .id("EL-001")
                .name("Keyboard")
                .price(new BigDecimal("299.99"))
                .availableQuantity(20)
                .build();
    }

    private Cart createCart() {
        Cart cart = new Cart();

        cartService.addProductToCart(
                cart,
                createKeyboard(),
                2
        );
        return cart;
    }

    @Test
    void shouldThrowExceptionWhenProductIsNotAvailable() {

        Electronics keyboard = Electronics.builder()
                .id("EL-001")
                .name("Keyboard")
                .price(new BigDecimal("299.99"))
                .availableQuantity(1)
                .build();

        Cart cart = new Cart();

        cartService.addProductToCart(
                cart,
                keyboard,
                2
        );

        assertThrows(
                ProductNotAvailableException.class,
                () -> orderProcessor.createOrder(
                        createCustomer(),
                        cart
                )
        );
    }
}
