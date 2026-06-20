package com.store.service;

import com.store.domain.cart.Cart;
import com.store.domain.cart.CartItem;
import com.store.domain.product.Product;

import java.util.Objects;

public class CartService {
    // LSP: works with any Product subtype through the Product abstraction.
    public void addProductToCart(
            Cart cart,
            Product product,
            int quantity){

        Objects.requireNonNull(cart, "Cart cannot be null");
        Objects.requireNonNull(product, "Product cannot be null");

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero");
        }

        cart.getItems()
                .stream()
                .filter(item ->
                        item.getProduct()
                                .getId()
                                .equals(product.getId()))
                .findFirst()
                .ifPresentOrElse(
                        item -> item.increaseQuantity(quantity),
                        () -> cart.addItem(
                                new CartItem(product, quantity))
                );
    }

    public void removeProductFromCart(
            Cart cart,
            String productId) {
        Objects.requireNonNull(cart, "Cart cannot be null");
        Objects.requireNonNull(productId, "Product id cannot be null");

        cart.getItems()
                .stream()
                .filter(item ->
                        item.getProduct()
                                .getId()
                                .equals(productId))
                .findFirst()
                .ifPresent(cart::removeItem);
    }

    public void clearCart(Cart cart) {
        Objects.requireNonNull(cart, "Cart cannot be null");

        cart.clear();
    }
}
