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
            String url = System.getenv().getOrDefault(
                    "OB_DB_URL",
                    "jdbc:mysql://127.0.0.1:3306/pahanaedu?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&connectionTimeZone=UTC&characterEncoding=UTF-8&connectTimeout=5000&socketTimeout=5000");
            String user = System.getenv().getOrDefault("OB_DB_USER", "root");
            String pass = System.getenv().getOrDefault("OB_DB_PASS", "");
            connection = DriverManager.getConnection(url, user, pass);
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
