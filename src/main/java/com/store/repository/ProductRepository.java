package com.store.repository;

import com.store.domain.product.Product;

import java.util.*;
// Repository Pattern: provides CRUD operations for Product entities.
public class ProductRepository {
    // LSP: stores all Product subtypes through the Product abstraction.
    private final Map<String, Product> products = new HashMap<>();

    public void save(Product product) {
        Objects.requireNonNull(product, "Product cannot be null");

        if (products.containsKey(product.getId())) {
            throw new IllegalArgumentException(
                    "Product with id " + product.getId() + " already exists"
            );
        }

        products.put(product.getId(), product);
    }

    public Optional<Product> findById(String productId) {
        Objects.requireNonNull(productId, "Product ID must not be null");

        return Optional.ofNullable(products.get(productId));
    }

    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    public boolean existsById(String productId) {
        Objects.requireNonNull(productId, "Product ID must not be null");

        return products.containsKey(productId);
    }

    public void deleteById(String productId) {
        Objects.requireNonNull(productId, "Product ID must not be null");

        products.remove(productId);
    }

    public int count() {
        return products.size();
    }

    public void update(Product product) {
        Objects.requireNonNull(product, "Product cannot be null");

        if (!products.containsKey(product.getId())) {
            throw new IllegalArgumentException(
                    "Product with id " + product.getId() + " does not exist");
        }

        products.put(product.getId(), product);
    }
}
