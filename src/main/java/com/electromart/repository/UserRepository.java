

package com.electromart.repository;

import com.electromart.database.DatabaseConnection;
import com.electromart.model.User;
import com.electromart.model.Customer;
import com.electromart.model.Administrator;
import com.electromart.util.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserRepository {

    public int registerUser(User user) throws SQLException {

        String sql = """
                INSERT INTO users
                (full_name, email, password, phone_number, role)
                VALUES (?, ?, ?, ?, ?)
                """;

        String role;

        if (user instanceof Administrator) {
            role = "ADMIN";
        } else {
            role = "CUSTOMER";
        }

        String hashedPassword =
                PasswordUtil.hashPassword(user.getPassword());

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(
                             sql,
                             PreparedStatement.RETURN_GENERATED_KEYS
                     )) {

            statement.setString(1, user.getFullName());
            statement.setString(2, user.getEmail());
            statement.setString(3, hashedPassword);
            statement.setString(4, user.getPhoneNumber());
            statement.setString(5, role);

            statement.executeUpdate();

            try (ResultSet generatedKeys =
                         statement.getGeneratedKeys()) {

                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                }
            }
        }

        throw new SQLException("User registration failed.");
    }

    public User findUserByEmail(String email) throws SQLException {

        String sql = """
                SELECT user_id, full_name, email, password,
                       phone_number, role
                FROM users
                WHERE email = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, email);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    int userId = resultSet.getInt("user_id");
                    String fullName = resultSet.getString("full_name");
                    String userEmail = resultSet.getString("email");
                    String password = resultSet.getString("password");
                    String phoneNumber =
                            resultSet.getString("phone_number");

                    String role = resultSet.getString("role");

                    if ("ADMIN".equalsIgnoreCase(role)) {
                        return new Administrator(
                                userId,
                                fullName,
                                userEmail,
                                password,
                                phoneNumber
                        );
                    }

                    return new Customer(
                            userId,
                            fullName,
                            userEmail,
                            password,
                            phoneNumber
                    );
                }
            }
        }

        return null;
    }
   //a method that will securely create an administrator account
    public boolean hasAdministrator() throws SQLException {

        String sql = "SELECT COUNT(*) FROM users WHERE role = 'ADMIN'";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            if (resultSet.next()) {
                return resultSet.getInt(1) > 0;
            }
        }

        return false;
    }

}
/**
 * This class registers customers and administartors in MySQL.
 * Hashes passwords before inserting and storing them
 * Retrieves an account using its email address
 * Identifies whether the account is for a customer or an administrator.
 */