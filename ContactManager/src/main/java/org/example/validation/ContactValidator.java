package org.example.validation;

public class ContactValidator {
    public boolean validateName(String name) {
        return name.matches("^[A-Za-z]+$");
    }

    public boolean validateEmail(String email) {
        return email.matches("^[A-Za-z.]+@[A-Za-z0-9]$");
    }

    public boolean validateMobile(String mobile) {
        return mobile.matches("^\\d{10}$");
    }
}
