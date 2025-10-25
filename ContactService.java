package contact;

// ContactService.java
// Simple in-memory service that manages Contact objects.
// Supports add, delete, and update operations for contact fields.

import java.util.HashMap;
import java.util.Map;

public class ContactService {
    // store contacts in a hash map keyed by contactId
    private final Map<String, Contact> contacts = new HashMap<>();

    // Add a contact to the service. ID must be unique.
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }
        String id = contact.getContactId();
        if (contacts.containsKey(id)) {
            throw new IllegalArgumentException("Contact ID already exists");
        }
        contacts.put(id, contact);
    }

    // Delete a contact by ID. Throws if ID not found.
    public void deleteContact(String contactId) {
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact ID not found");
        }
        contacts.remove(contactId);
    }

    // Update first name for a given contact ID.
    public void updateFirstName(String contactId, String firstName) {
        getContact(contactId).setFirstName(firstName);
    }

    // Update last name for a given contact ID.
    public void updateLastName(String contactId, String lastName) {
        getContact(contactId).setLastName(lastName);
    }

    // Update phone for a given contact ID.
    public void updatePhone(String contactId, String phone) {
        getContact(contactId).setPhone(phone);
    }

    // Update address for a given contact ID.
    public void updateAddress(String contactId, String address) {
        getContact(contactId).setAddress(address);
    }

    // Public helper to retrieve a contact by ID. Throws if ID not found.
    // Made public so tests and other classes can inspect contacts.
    public Contact getContact(String contactId) {
        Contact contact = contacts.get(contactId);
        if (contact == null) {
            throw new IllegalArgumentException("Contact ID not found");
        }
        return contact;
    }
}
