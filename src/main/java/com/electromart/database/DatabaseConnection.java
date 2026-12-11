/*package com.electromart.database;

public class DatabaseConnection {
}
*/


package com.electromart.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/electromart_db";

    private static final String USERNAME =
            System.getenv("DB_USERNAME");

    private static final String PASSWORD =
            System.getenv("DB_PASSWORD");

    /*public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }*/
    public static Connection getConnection() throws SQLException {

        if (USERNAME == null || PASSWORD == null) {
            throw new SQLException(
                    "Database credentials are missing. " +
                            "Please configure DB_USERNAME and DB_PASSWORD."
            );
        }

        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
