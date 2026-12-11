

package com.electromart.service;

import com.electromart.model.Administrator;
import com.electromart.repository.UserRepository;

import java.sql.SQLException;

public class AdminSetupService {

    private final UserRepository userRepository;

    public AdminSetupService() {
        this.userRepository = new UserRepository();
    }

    public int createFirstAdministrator(
            String fullName,
            String email,
            String password,
            String phoneNumber
    ) throws SQLException {

        if (userRepository.hasAdministrator()) {
            throw new IllegalStateException(
                    "An administrator account already exists."
            );
        }

        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException(
                    "Administrator name is required."
            );
        }

        if (email == null ||
                !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException(
                    "Enter a valid email address."
            );
        }

        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters."
            );
        }

        if (phoneNumber == null ||
                !phoneNumber.matches("\\+?254[17]\\d{8}")) {
            throw new IllegalArgumentException(
                    "Enter a valid Kenyan phone number."
            );
        }

        Administrator administrator = new Administrator(
                0,
                fullName,
                email,
                password,
                phoneNumber
        );

        return userRepository.registerUser(administrator);
    }
    /*
     *  It creates an administrator account through the existing repository, which hashes the password before storing it. It also prevents creating another administrator through this initial setup process once one exists.
     */
}
