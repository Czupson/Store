package com.store.domain.customer;

import lombok.Getter;

import java.util.Objects;

@Getter
// SRP: Customer stores customer data and validates its state.
public class Customer {
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String id;

    public Customer(String id,
                    String firstName,
                    String lastName,
                    String email) {
        this.id = validate(id, "Customer ID");
        this.firstName = validate(firstName, "First name");
        this.lastName = validate(lastName, "Last name");
        this.email = validate(email, "Email");
    }
    // DRY: common validation logic reused for all customer fields.
    private String validate(String value, String fieldName) {

        Objects.requireNonNull(value, fieldName + "cannot be null");

        if (value.isBlank()) {
            throw new IllegalArgumentException(
                    fieldName + " cannot be blank"
            );
        }
        return value;
    }
}
