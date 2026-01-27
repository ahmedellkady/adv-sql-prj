package com.example.dao;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public final class Db {

    private static String url;
    private static String user;
    private static String password;

    static {
        try {
            Properties props = new Properties();
            try (InputStream in = Db.class.getResourceAsStream("/application.properties")) {
                if (in == null) {
                    throw new RuntimeException("application.properties NOT found in classpath");
                }
                props.load(in);
            }

            url = props.getProperty("db.url");
            user = props.getProperty("db.user");
            password = props.getProperty("db.password");

            if (url == null || user == null || password == null) {
                throw new RuntimeException("Database properties are missing in application.properties");
            }

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize database configuration", e);
        }
    }

    private Db() {
        // prevent instantiation
    }

    public static Connection getConnection() {
        try {
            Connection con = DriverManager.getConnection(url, user, password);
            return con;
        } catch (Exception e) {
            throw new RuntimeException("Database connection failed: " + e.getMessage(), e);
        }
    }
}
