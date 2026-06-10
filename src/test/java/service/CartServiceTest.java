package service;


import com.store.domain.cart.Cart;
import com.store.domain.product.Electronics;
import com.store.service.CartService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;


public class CartServiceTest {

    private CartService cartService;
    private Cart cart;

    @BeforeEach
    void setUp() {
        cartService = new CartService();
        cart = new Cart();
    }

    @Test
    void shouldAddProductToCart() {
        Electronics keyboard = createKeyboard();

        cartService.addProductToCart(
                cart,
                keyboard,
                2
        );

        assertEquals(1, cart.getItems().size());
        assertEquals(2, cart.getItems().get(0).getQuantity());
    }

    @Test
    void shouldIncreaseQuantityWhenProductAlreadyExists() {
        Electronics keyboard = createKeyboard();

        cartService.addProductToCart(
                cart,
                keyboard,
                2
        );

        cartService.addProductToCart(
                cart,
                keyboard,
                3
        );

        assertEquals(1, cart.getItems().size());
        assertEquals(5, cart.getItems().get(0).getQuantity());
    }

    @Test
    void shouldRemoveProductFromCart() {

        Electronics keyboard = createKeyboard();

        cartService.addProductToCart(
                cart,
                keyboard,
                2
        );

        cartService.removeProductFromCart(
                cart,
                keyboard.getId()
        );

        assertTrue(cart.isEmpty());
    }

    @Test
    void shouldClearCart() {

        Electronics keyboard = createKeyboard();

        cartService.addProductToCart(
                cart,
                keyboard,
                2
        );

        cartService.clearCart(cart);

        assertTrue(cart.isEmpty());
    }

    @Test
    void shouldThrowExceptionWhenQuantityIsInvalid() {

        Electronics keyboard = createKeyboard();

        assertThrows(
                IllegalArgumentException.class,
                () -> cartService.addProductToCart(
                        cart,
                        keyboard,
                        0
                )
        );
    }

    @Test
    void shouldThrowExceptionWhenCartIsNull() {

        Electronics keyboard = createKeyboard();

        assertThrows(
                NullPointerException.class,
                () -> cartService.addProductToCart(
                        null,
                        keyboard,
                        1
                )
        );
    }

    @Test
    void shouldThrowExceptionWhenProductIsNull() {

        assertThrows(
                NullPointerException.class,
                () -> cartService.addProductToCart(
                        cart,
                        null,
                        1
                )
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
}



