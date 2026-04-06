package com.example.contact.service;

import com.example.contact.model.Contact;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ContactService {

    private Map<Long, Contact> contactMap = new HashMap<>();
    private Long idCounter = 1L;

    // CREATE
    public Contact addContact(Contact contact) {
        contact.setId(idCounter++);
        contactMap.put(contact.getId(), contact);
        return contact;
    }

    // READ ALL
    public List<Contact> getAllContacts() {
        return new ArrayList<>(contactMap.values());
    }

    // READ BY ID
    public Contact getContactById(Long id) {
        return contactMap.get(id);
    }

    // UPDATE
    public Contact updateContact(Long id, Contact contact) {
        if (contactMap.containsKey(id)) {
            contact.setId(id);
            contactMap.put(id, contact);
            return contact;
        }
        return null;
    }

    // DELETE
    public String deleteContact(Long id) {
        contactMap.remove(id);
        return "Contact deleted successfully";
    }
}