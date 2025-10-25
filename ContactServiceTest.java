package contact;

// ContactServiceTest.java
// Unit tests for ContactService verifying add, delete, and update behavior.

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactServiceTest {

    private ContactService service;
    private Contact contact;

    @BeforeEach
    public void setUp() {
        // Fresh service and one contact before each test
        service = new ContactService();
        contact = new Contact("123", "John", "Doe", "1234567890", "123 Main St");
        service.addContact(contact);
    }

    @Test
    public void testAddDuplicateContact() {
        // Adding the same contact again should throw because ID exists
        assertThrows(IllegalArgumentException.class, () -> service.addContact(contact));
    }

    @Test
    public void testDeleteContact() {
        // Delete existing contact, then deleting again should throw
        service.deleteContact("123");
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("123"));
    }

    @Test
    public void testUpdateContactFields() {
        // Update each updatable field and confirm the updates happened
        service.updateFirstName("123", "Jane");
        service.updateLastName("123", "Smith");
        service.updatePhone("123", "0987654321");
        service.updateAddress("123", "456 Elm St");

        Contact updated = service.getContact("123");
        assertEquals("Jane", updated.getFirstName());
        assertEquals("Smith", updated.getLastName());
        assertEquals("0987654321", updated.getPhone());
        assertEquals("456 Elm St", updated.getAddress());
    }

    @Test
    public void testGetContactNotFoundThrows() {
        // Attempting to get a contact that doesn't exist should throw
        assertThrows(IllegalArgumentException.class, () -> service.getContact("nope"));
    }
}
