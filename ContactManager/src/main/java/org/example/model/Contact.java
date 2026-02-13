package org.example.model;


import java.util.Objects;
import java.util.UUID;

public class Contact {
    private final String id;
    private String name;
    private String email;
    private String mobile;


    public Contact() {
        this.id = UUID.randomUUID().toString();
    }

    public Contact(String name, String email, String mobile) {
        this();

        this.name = name;
        this.email = email;
        this.mobile = mobile;
    }

    public String getId() {
        return this.id;
    }


    public String getName() {
        return this.name;
    }

    public void setName(String name) {

        this.name = name;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {

        this.email = email;
    }

    public String getMobile() {
        return this.mobile;
    }

    public void setMobile(String mobile) {

        this.mobile = mobile;
    }

    @Override
    public String toString() {
        return "[ id: " + id + ", name: " + name + ", email" + email + ", mobile" + mobile + " ]";
    }

    @Override
    public boolean equals(Object o) {
        Contact contact = (Contact) o;
        return Objects.equals(contact.getId(), this.id)
                && Objects.equals(contact.getName(), this.name)
                && Objects.equals(contact.getEmail(), this.email)
                && Objects.equals(contact.getMobile(), this.mobile);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.name, this.email, this.mobile);
    }

}
