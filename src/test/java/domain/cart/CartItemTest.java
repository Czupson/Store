package domain.cart;

import com.store.domain.cart.CartItem;
import com.store.domain.product.Electronics;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CartItemTest {

    @Test
    void  shouldCreateCartItem() {
        Electronics product = createElectronics();

        CartItem cartItem = new CartItem(product, 2);

        assertEquals(product, cartItem.getProduct());
        assertEquals(2, cartItem.getQuantity());
    }

    @Test
    void shouldThrowExceptionWhenQuantityIsInvalid() {

        Electronics product = createElectronics();

        assertThrows(
                IllegalArgumentException.class,
                () -> new CartItem(product, 0)
        );
    }

    @Test
    void shouldIncreaseQuantity() {

        Electronics product = createElectronics();

        CartItem cartItem = new CartItem(product, 2);

        cartItem.increaseQuantity(3);

        assertEquals(5, cartItem.getQuantity());
    }

    @Test
    void shouldDecreaseQuantity() {

        Electronics product = createElectronics();

        CartItem cartItem = new CartItem(product, 5);

        cartItem.decreaseQuantity(2);

        assertEquals(3, cartItem.getQuantity());
    }

    @Test
    void shouldThrowExceptionWhenRemovingTooManyItems() {

        Electronics product = createElectronics();

        CartItem cartItem = new CartItem(product, 2);

        assertThrows(
                IllegalArgumentException.class,
                () -> cartItem.decreaseQuantity(3)
        );
    }

    @Test
    void shouldCalculateCartItemTotalPrice() {

        Electronics keyboard = Electronics.builder()
                .id("EL-001")
                .name("Keyboard")
                .price(new BigDecimal("299.99"))
                .availableQuantity(20)
                .build();

        CartItem cartItem = new CartItem(keyboard, 2);

        assertEquals(
                new BigDecimal("599.98"),
                cartItem.getTotalPrice()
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
