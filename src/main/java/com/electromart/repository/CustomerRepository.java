
package com.electromart.repository;

import com.electromart.database.DatabaseConnection;
import com.electromart.model.Customer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerRepository {

    public Customer findCustomerById(int customerId)
            throws SQLException {

        String sql = "SELECT user_id, full_name, email, phone_number " +
                "FROM users WHERE user_id = ? AND role = 'CUSTOMER'";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, customerId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return new Customer(
                            result.getInt("user_id"),
                            result.getString("full_name"),
                            result.getString("email"),
                            "",
                            result.getString("phone_number")
                    );
                }
            }
        }

        return null;
    }

    public List<Customer> getAllCustomers() throws SQLException {

        List<Customer> customers = new ArrayList<>();

        String sql = "SELECT user_id, full_name, email, phone_number " +
                "FROM users WHERE role = 'CUSTOMER'";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                Customer customer = new Customer(
                        result.getInt("user_id"),
                        result.getString("full_name"),
                        result.getString("email"),
                        "",//empty since its for retrieving customer details and not authentication.
                        result.getString("phone_number")
                );

                customers.add(customer);
            }
        }

        return customers;
    }
}
