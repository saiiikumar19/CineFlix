package com.cineflix.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Central JDBC connection factory.
 * Update URL / USER / PASSWORD for your MySQL instance.
 */
public class DBConnection {
    private static final String URL  = "jdbc:mysql://localhost:3306/cineflix?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "na19";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL JDBC driver not found. Add mysql-connector-j to WEB-INF/lib.", e);
        }
    }

    public static Connection get() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
