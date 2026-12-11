/*
This class checks login credentials and verifies whether the user is a customer or an administrator.
✓It also verifies the entered password against the stored hashPassword and returns the authenticated user only when the details match.
 */

package com.electromart.service;

import com.electromart.model.User;
import com.electromart.repository.UserRepository;
import com.electromart.util.PasswordUtil;

import java.sql.SQLException;

public class AuthenticationService {

    private final UserRepository userRepository;

    public AuthenticationService() {
        this.userRepository = new UserRepository();
    }

    public User login(String email, String password)
            throws SQLException {

        if (email == null || email.isBlank()
                || password == null || password.isBlank()) {
            return null;
        }

        User user = userRepository.findUserByEmail(email);

        if (user == null) {
            return null;
        }

        boolean validPassword = PasswordUtil.verifyPassword(
                password,
                user.getPassword()
        );

        return validPassword ? user : null;
    }
}
