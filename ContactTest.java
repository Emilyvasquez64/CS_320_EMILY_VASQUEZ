package contact;

// ContactTest.java
// Unit tests for the Contact class ensuring validation rules and setters work.

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactTest {

    @Test
    public void testValidContactCreation() {
        // Create a valid contact and confirm fields are set
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Main St");
        assertEquals("123", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Doe", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }

    @Test
    public void testInvalidContactId() {
        // Null ID and too-long ID should throw
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(null, "John", "Doe", "1234567890", "123 Main St"));
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("12345678901", "John", "Doe", "1234567890", "123 Main St"));
    }

    @Test
    public void testInvalidPhone() {
        // Phone that isn't exactly 10 digits should throw
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("123", "John", "Doe", "12345", "123 Main St"));
    }

    @Test
    public void testUpdateFirstName() {
        // Setting a new valid first name should work
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Main St");
        contact.setFirstName("Jane");
        assertEquals("Jane", contact.getFirstName());
    }

    @Test
    public void testUpdateInvalidFirstNameThrows() {
        Contact contact = new Contact("123", "John", "Doe", "1234567890", "123 Main St");
        // null or too long should throw
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("thisnameistoolong"));
    }
}
