package com.store.ui;

import com.store.domain.cart.Cart;
import com.store.domain.customer.Customer;
import com.store.domain.order.Order;
import com.store.domain.product.Computer;
import com.store.domain.product.Electronics;
import com.store.domain.product.Product;
import com.store.domain.product.Smartphone;
import com.store.repository.ProductRepository;
import com.store.service.CartService;
import com.store.service.OrderProcessor;
import com.store.service.ProductManager;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;
// Facade: provides a simplified interface to the store functionality.
public class ConsoleMenu {
    private final Scanner scanner = new Scanner(System.in);

    private final ProductRepository productRepository = new ProductRepository();

    private ProductManager productManager = new ProductManager(productRepository);

    private final Cart cart = new Cart();

    private final CartService cartService = new CartService();

    private final OrderProcessor orderProcessor = new OrderProcessor();

    public void start() {
        loadSampleProducts();

        boolean running = true;

        while (running) {

            try {

                printMenu();

                int choice = Integer.parseInt(
                        scanner.nextLine()
                );

                switch (choice) {
                    case 1 -> showProducts();
                    case 2 -> addProductToCart();
                    case 3 -> showCart();
                    case 4 -> createOrder();
                    case 5 -> running = false;
                    default -> System.out.println(
                            "Invalid option"
                    );
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number."
                );

            } catch (RuntimeException e) {

                System.out.println(
                        e.getMessage()
                );
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("ONLINE STORE");
        System.out.println("1. Show products");
        System.out.println("2. Add product to cart");
        System.out.println("3. View cart");
        System.out.println("4. Create order");
        System.out.println("5. Exit");
    }

    private void showProducts() {
        // LSP: UI works with all Product implementations through Product abstraction
        List<Product> products =
                productManager.getAllProducts();

        for (Product product : products) {

            System.out.println(
                    product.getId()
                            + " | "
                            + product.getName()
                            + " | "
                            + product.getPrice()
            );
        }
    }

    private void addProductToCart() {
        System.out.print("Product id: ");
        String productId = scanner.nextLine();

        System.out.print("Quantity: ");
        int quantity =
                Integer.parseInt(scanner.nextLine());

        Product product =
                productManager.getProduct(productId);

        cartService.addProductToCart(
                cart,
                product,
                quantity
        );

        System.out.println(
                "Product added to cart"
        );
    }

    private void showCart() {
        cart.getItems()
                .forEach(item ->
                        System.out.println(
                                item.getProduct().getName()
                                        + " x"
                                        + item.getQuantity()
                        ));

        System.out.println(
                "Total: "
                        + cart.getTotalPrice()
        );
    }

    private void createOrder() {
        Customer customer = new Customer(
                "CUST-001",
                "Jan",
                "Kowalski",
                "jan@gmail.com"
        );

        Order order =
                orderProcessor.createOrder(
                        customer,
                        cart
                );

        System.out.println();

        System.out.println(
                orderProcessor.generateInvoice(order)
        );
    }

    private void loadSampleProducts() {
        productManager.addProduct(
                Electronics.builder()
                        .id("EL-001")
                        .name("Keyboard")
                        .price(new BigDecimal("299.99"))
                        .availableQuantity(20)
                        .build()
        );

        productManager.addProduct(
                Smartphone.builder()
                        .id("SP-001")
                        .name("Galaxy S25")
                        .price(new BigDecimal("3999.99"))
                        .availableQuantity(10)
                        .color("Black")
                        .batteryCapacity(5000)
                        .build()
        );

        productManager.addProduct(
                Computer.builder()
                        .id("PC-001")
                        .name("Gaming PC")
                        .price(new BigDecimal("5999.99"))
                        .availableQuantity(5)
                        .processor("Intel i7")
                        .ram(32)
                        .disk(1000)
                        .graphicCard("RTX 4070")
                        .powerSupply("750W")
                        .build()
        );
    }
}
