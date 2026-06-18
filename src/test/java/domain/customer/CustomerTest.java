package domain.customer;

import com.store.domain.customer.Customer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CustomerTest {

    @Test
    void shouldCreateCustomer() {

        Customer customer = new Customer(
                "CUST-001",
                "Jan",
                "Kowalski",
                "jan.kowalski@gmail.com"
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
                        null,
                        "Jan",
                        "Kowalski",
                        "jan.kowalski@gmail.com"
                )
        );
    }

    @Test
    void shouldThrowExceptionWhenFirstNameIsBlank() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Customer(
                        "CUST-001",
                        "",
                        "Kowalski",
                        "jan.kowalski@gmail.com"
                )
        );
    }
    @Test
    void shouldThrowExceptionWhenLastNameIsBlank() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Customer(
                        "CUST-001",
                        "Jan",
                        "",
                        "jan.kowalski@gmail.com"
                )
        );
    }

    @Test
    void shouldThrowExceptionWhenEmailIsBlank() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Customer(

                        "CUST-001",
                        "Jan",
                        "Kowalski",
                        ""
                )
        );
    }
}
