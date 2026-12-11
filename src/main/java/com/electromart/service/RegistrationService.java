/*
✓This class validates new customer information before registering the customer
✓After validating the details it then creates a Customer object then sends it to UserRepository for storage.
 */

package com.electromart.service;

import com.electromart.model.Customer;
import com.electromart.repository.UserRepository;

import java.sql.SQLException;

public class RegistrationService {

    private final UserRepository userRepository;

    public RegistrationService() {
        this.userRepository = new UserRepository();
    }

    public int registerCustomer(
            String fullName,
            String email,
            String password,
            String phoneNumber
    ) throws SQLException {

        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException(
                    "Full name is required."
            );
        }

        if (email == null
                || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException(
                    "Enter a valid email address."
            );
        }

        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters."
            );
        }

        if (phoneNumber == null
                || !phoneNumber.matches("\\+?254[17]\\d{8}")) {
            throw new IllegalArgumentException(
                    "Enter a valid Kenyan phone number."
            );
        }

        Customer customer = new Customer(
                0,
                fullName,
                email,
                password,
                phoneNumber
        );

        return userRepository.registerUser(customer);
    }
}
