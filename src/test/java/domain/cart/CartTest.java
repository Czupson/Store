package domain.cart;

import com.store.domain.cart.Cart;
import com.store.domain.cart.CartItem;
import com.store.domain.product.Electronics;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class CartTest {
    @Test
    void shouldCreateEmptyCart() {

        Cart cart = new Cart();

        assertTrue(cart.isEmpty());
    }

    @Test
    void shouldAddItemToCart() {

        Cart cart = new Cart();

        Electronics product = createElectronics();

        cart.addItem(new CartItem(product, 2));

        assertEquals(1, cart.getItems().size());
    }

    @Test
    void shouldReturnFalseWhenCartContainsItems() {

        Cart cart = new Cart();

        cart.addItem(new CartItem(createElectronics(), 1));

        assertFalse(cart.isEmpty());
    }

    @Test
    void shouldCalculateCartTotalPrice() {

        Cart cart = new Cart();

        Electronics keyboard = Electronics.builder()
                .id("EL-001")
                .name("Keyboard")
                .price(new BigDecimal("300"))
                .availableQuantity(20)
                .build();

        cart.addItem(new CartItem(keyboard, 2));

        assertEquals(
                new BigDecimal("600"),
                cart.getTotalPrice()
        );
    }

    @Test
    void shouldCalculateTotalPriceForMultipleItems() {

        Cart cart = new Cart();

        Electronics keyboard = Electronics.builder()
                .id("EL-001")
                .name("Keyboard")
                .price(new BigDecimal("300"))
                .availableQuantity(20)
                .build();

        Electronics mouse = Electronics.builder()
                .id("EL-002")
                .name("Mouse")
                .price(new BigDecimal("200"))
                .availableQuantity(20)
                .build();

        cart.addItem(new CartItem(keyboard, 2));
        cart.addItem(new CartItem(mouse, 1));

        assertEquals(
                new BigDecimal("800"),
                cart.getTotalPrice()
        );
    }

    @Test
    void shouldReturnUnmodifiableItemsList() {

        Cart cart = new Cart();

        assertThrows(
                UnsupportedOperationException.class,
                () -> cart.getItems().add(null)
        );
    }

    private Electronics createElectronics() {
        return Electronics.builder()
                .id("EL-001")
                .name("Keyboard")
                .price(new BigDecimal("299.99"))
                .availableQuantity(20)
                .build();
    }
}
