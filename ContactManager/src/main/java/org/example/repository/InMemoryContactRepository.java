package org.example.repository;
import org.example.model.Contact;

import java.util.*;

public class InMemoryContactRepository implements ContactRepository {
    private Map<String, Contact> contacts;

    public  InMemoryContactRepository() {
        this.contacts = new HashMap<>();
    }

    @Override
    public void save(Contact contact) {

        contacts.put(contact.getId(), contact);
    }

    @Override
    public Optional<Contact> findById(String id) {

        return Optional.ofNullable(contacts.get(id));
    }

    @Override
    public List<Contact> findAll() {

        return new ArrayList<>(contacts.values());
    }

    @Override
    public Optional<Contact> findByEmail(String email) {
        return contacts.values().stream()
                .filter(contact -> contact.getEmail().equals(email))
                .findFirst();
    }

    @Override
    public Optional<Contact> deleteById(String id) {
        return Optional.ofNullable(contacts.remove(id));
    }

    @Override
    public Optional<Contact> update(String id, Contact updatedContact) {
        if(!contacts.containsKey(id)) {
            return Optional.empty();
        }

        contacts.put(id, updatedContact);
        return Optional.ofNullable(updatedContact);
    }

    @Override
    public boolean existsById(String id) {
        return contacts.containsKey(id);
    }
}
