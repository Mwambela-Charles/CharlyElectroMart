package com.electromart.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseTest {

    public static void main(String[] args) {

        String insertSQL = """
                INSERT INTO products
                (product_name, description, category, price,
                 stock_quantity, product_type)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            // Insert a sample product
            try (PreparedStatement statement =
                         connection.prepareStatement(insertSQL)) {

                statement.setString(1, "Samsung Galaxy A55");
                statement.setString(2, "Samsung smartphone");
                statement.setString(3, "Smartphones");
                statement.setBigDecimal(4,
                        new java.math.BigDecimal("45000.00"));
                statement.setInt(5, 10);
                statement.setString(6, "PHYSICAL");

                int rowsInserted = statement.executeUpdate();

                System.out.println(
                        "Products inserted: " + rowsInserted
                );
            }

            // Retrieve products
            String selectSQL =
                    "SELECT product_id, product_name, price FROM products";

            try (PreparedStatement statement =
                         connection.prepareStatement(selectSQL);
                 ResultSet result = statement.executeQuery()) {

                System.out.println("\nElectroMart Products:");

                while (result.next()) {
                    System.out.println(
                            result.getInt("product_id") + " | " +
                                    result.getString("product_name") + " | KES " +
                                    result.getBigDecimal("price")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Database test failed!");
            e.printStackTrace();
        }
    }
}

