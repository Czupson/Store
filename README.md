# Online Store

## Overview

Online Store is a Java application that simulates an online electronics store. The system allows users to browse products, manage a shopping cart, create orders, generate invoices, apply discounts, and process orders asynchronously.

The project was developed using object-oriented programming principles and follows a layered architecture.

---

## Features

### Product Management

* Add products
* Remove products
* Update products
* View available products

### Product Types

* Computer
* Smartphone
* Electronics

### Shopping Cart

* Add products to cart
* Remove products from cart
* Clear cart
* Calculate total cart value

### Order Processing

* Create orders
* Generate invoices
* Update product stock after purchase
* Validate product availability

### Additional Features

* Discount support
* Custom exception handling
* In-memory order persistence
* Asynchronous order processing
* Multithreaded order handling
* Time zone support

---

## Technologies

* Java 17
* Maven
* Lombok
* JUnit 5
* Git
* GitHub Flow

---

## Project Structure

```text
src/main/java/com/store

├── domain
│   ├── cart
│   ├── customer
│   ├── order
│   └── product
│
├── exception
│
├── repository
│
├── service
│
├── ui
│
└── util
```

---

## Architecture

### Domain Layer

Contains business entities:

* Product
* Computer
* Smartphone
* Electronics
* Cart
* CartItem
* Customer
* Order

### Repository Layer

Responsible for data persistence:

* ProductRepository
* OrderRepository

### Service Layer

Contains business logic:

* ProductManager
* CartService
* OrderProcessor
* AsyncOrderProcessor
* DiscountService

### Exception Layer

Contains custom exceptions:

* EmptyCartException
* ProductNotFoundException
* ProductNotAvailableException
* OrderProcessingException

### UI Layer

Provides command-line interface:

* ConsoleMenu

---

## Application Workflow

### Product Management

The system supports management of electronic products available in the store. Products can be added, updated, removed, and displayed. The application supports different product types:

* Computer
* Smartphone
* Electronics

Each product type contains dedicated business attributes and validation rules.

### Shopping Cart

Customers can add products to a shopping cart, review cart contents, remove products, and calculate the total order value before checkout.

### Order Processing

The application allows customers to create orders based on cart contents. During order creation the system:

* validates product availability
* updates stock quantities
* generates an order
* records the order creation time
* generates an invoice

### Discount System

The system supports percentage-based discounts that can be applied to the total order value.

### Data Persistence

Orders and products are stored using repository classes that provide a simple persistence layer for the application.

### Error Handling

Custom exceptions are used to handle business scenarios such as:

* empty shopping cart
* unavailable products
* missing products
* order processing failures

### Concurrent and Asynchronous Processing

The application supports concurrent order processing using multithreading and asynchronous execution based on `CompletableFuture` and `ExecutorService`.

### Time Management

Order creation dates are generated with support for a predefined time zone to ensure consistent date and time handling across the application.

### Command Line Interface

The application provides a console-based user interface that allows users to:

* browse products
* add products to the cart
* view cart contents
* create orders
* exit the application

---

## Running the Application

### Build the project

```bash
mvn clean install
```

### Run the application

Start:

```text
StoreApplication.java
```

from your IDE.

---

## Running Tests

```bash
mvn test
```

---


