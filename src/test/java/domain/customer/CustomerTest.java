package domain.customer;

import com.store.domain.customer.Customer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CustomerTest {

    @Test
    void shouldCreateCustomer() {

        Customer customer = new Customer(
                "Jan",
                "Kowalski",
                "jan.kowalski@gmail.com",
                "CUST-001"
        );

        assertEquals("CUST-001", customer.getId());
        assertEquals("Jan", customer.getFirstName());
        assertEquals("Kowalski", customer.getLastName());
        assertEquals("jan.kowalski@gmail.com", customer.getEmail());
    }

    @Test
    void shouldThrowExceptionWhenIdIsNull() {
        assertThrows(
                NullPointerException.class,
                () -> new Customer(
                        "Jan",
                        "Kowalski",
                        "jan.kowalski@gmail.com",
                        null
                )
        );
    }

    @Test
    void shouldThrowExceptionWhenFirstNameIsBlank() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Customer(
                        "",
                        "Kowalski",
                        "jan.kowalski@gmail.com",
                        "CUST-001"
                )
        );
    }
    @Test
    void shouldThrowExceptionWhenLastNameIsBlank() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Customer(
                        "Jan",
                        "",
                        "jan.kowalski@gmail.com",
                        "CUST-001"
                )
        );
    }

    @Test
    void shouldThrowExceptionWhenEmailIsBlank() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Customer(

                        "Jan",
                        "Kowalski",
                        "",
                        "CUST-001"
                )
        );
    }
}
