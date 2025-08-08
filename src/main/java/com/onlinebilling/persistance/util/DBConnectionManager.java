package com.onlinebilling.persistance.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnectionManager {
    private static DBConnectionManager instance;
    private final Connection connection;

    private DBConnectionManager() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");  // MySQL 8+ driver
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/pahanaedu", // your DB name
                    "root",     // your WAMP MySQL username (default is "root")
                    ""          // password (WAMP default is empty)
            );
        } catch (ClassNotFoundException ex) {
            throw new RuntimeException("MySQL JDBC Driver not found", ex);
        }
    }

    public static DBConnectionManager getInstance() throws SQLException {
        if (instance == null || instance.getConnection().isClosed()) {
            instance = new DBConnectionManager();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
}
