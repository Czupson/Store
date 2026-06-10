package com.store.service;

import com.store.domain.product.Product;
import com.store.exception.ProductNotFoundException;
import com.store.repository.ProductRepository;

import java.util.List;

public class ProductManager {

    private final ProductRepository productRepository;

    public ProductManager(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void addProduct(Product product) {
        productRepository.save(product);
    }

    public void removeProduct(String productId) {
        productRepository.deleteById(productId);
    }

    public Product getProduct(String productId) {
        return productRepository.findById(productId)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                        "Product with id " + productId + " not found"));
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public void updateProduct(Product product) {
        productRepository.update(product);
    }
}
