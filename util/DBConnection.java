package com.jdbcconnectivity.HotelManagement.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/hotel_management_db";
    private static final String USER = "root";      // change if needed
    private static final String PASSWORD = "Harsh@123"; // change if needed

    public static Connection getConnection() {
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create connection
            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (Exception e) {
            throw new RuntimeException("MySQL Connection Failed", e);
        }
    }
}
