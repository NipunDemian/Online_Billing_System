package com.onlinebilling.persistance.util;

import java.io.InputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnectionManager {
    private static DBConnectionManager instance;
    private final Connection connection;

    private DBConnectionManager() throws SQLException {
        try {
            // Load application.properties from classpath (src/main/resources)
            Properties props = new Properties();
            ClassLoader cl = Thread.currentThread().getContextClassLoader();
            try (InputStream in = cl.getResourceAsStream("application.properties")) {
                if (in != null) {
                    props.load(in);
                }
            }

            // Resolve with environment overrides first, then properties, then defaults
            String driver = envOrProp(props, "OB_DB_DRIVER", "db.driver", "com.mysql.cj.jdbc.Driver");
            String url = envOrProp(props, "OB_DB_URL", "db.url", "jdbc:mysql://127.0.0.1:3306/pahanaedu?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&connectionTimeZone=UTC&characterEncoding=UTF-8&connectTimeout=5000&socketTimeout=5000");
            String user = envOrProp(props, "OB_DB_USER", "db.user", "root");
            String pass = envOrProp(props, "OB_DB_PASS", "db.pass", "");

            Class.forName(driver); // Ensure driver loaded
            connection = DriverManager.getConnection(url, user, pass);
        } catch (ClassNotFoundException | IOException ex) {
            throw new RuntimeException("Failed to initialize database connection (driver/properties)", ex);
        }
    }

    private static String envOrProp(Properties props, String envKey, String propKey, String defVal) {
        String envVal = System.getenv(envKey);
        if (envVal != null && !envVal.isEmpty()) return envVal;
        String propVal = props.getProperty(propKey);
        if (propVal != null && !propVal.isEmpty()) return propVal;
        return defVal;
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
