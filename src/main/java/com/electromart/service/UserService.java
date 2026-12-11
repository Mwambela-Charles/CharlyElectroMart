/*
 * The service layer connects the repository classes to the business logic in that:
 * -Acustomer registers by calling the UserRepository
 * -An admnistrator adds a product and a customer places an order
 *~~The service validates the customer's information, creates a Customer object, and sends it to UserRepository for database registration.
 */

package com.electromart.service;

import com.electromart.model.Customer;
import com.electromart.repository.UserRepository;

import java.sql.SQLException;

public class UserService {

    private final UserRepository userRepository;

    public UserService() {
        this.userRepository = new UserRepository();
    }

    public int registerCustomer(String fullName, String email,
                                String password, String phoneNumber)
            throws SQLException {

        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException(
                    "Full name is required.");
        }

        if (email == null || !email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException(
                    "Enter a valid email address.");
        }

        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters.");
        }

        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException(
                    "Phone number is required.");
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
