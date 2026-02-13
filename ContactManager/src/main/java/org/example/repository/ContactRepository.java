package org.example.repository;

import org.example.model.Contact;

import java.util.List;
import java.util.Optional;

public interface ContactRepository {
    void save(Contact contact);

    Optional<Contact> findById(String id);

    List<Contact> findAll();

    Optional<Contact> findByEmail(String email);

    Optional<Contact> update(String id, Contact updatedContact);

    Optional<Contact> deleteById(String id);

    boolean existsById(String id);
}
