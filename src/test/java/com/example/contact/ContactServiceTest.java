package com.example.contact;

import com.example.contact.model.Contact;
import com.example.contact.service.ContactService;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactServiceTest {

    ContactService contactService = new ContactService();

    @Test
    void testAddContact() {
        Contact contact = new Contact(null, "Yukesh", "y@gmail.com", "1234567890");
        Contact saved = contactService.addContact(contact);

        assertNotNull(saved.getId());
        assertEquals("Yukesh", saved.getName());
    }

    @Test
    void testGetAllContacts() {
        contactService.addContact(new Contact(null, "A", "a@gmail.com", "111"));
        contactService.addContact(new Contact(null, "B", "b@gmail.com", "222"));

        assertEquals(2, contactService.getAllContacts().size());
    }

    @Test
    void testGetContactById() {
        Contact contact = contactService.addContact(
                new Contact(null, "Test", "t@gmail.com", "333"));

        Contact found = contactService.getContactById(contact.getId());

        assertEquals("Test", found.getName());
    }

    @Test
    void testUpdateContact() {
        Contact contact = contactService.addContact(
                new Contact(null, "Old", "old@gmail.com", "444"));

        Contact updated = new Contact(null, "New", "new@gmail.com", "555");
        contactService.updateContact(contact.getId(), updated);

        Contact result = contactService.getContactById(contact.getId());

        assertEquals("New", result.getName());
    }

    @Test
    void testDeleteContact() {
        Contact contact = contactService.addContact(
                new Contact(null, "Delete", "d@gmail.com", "666"));

        contactService.deleteContact(contact.getId());

        assertNull(contactService.getContactById(contact.getId()));
    }
}