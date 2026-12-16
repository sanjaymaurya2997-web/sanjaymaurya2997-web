package com.college.sms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {
    private static final String URL =
            System.getenv().getOrDefault("SMS_DB_URL",
                    "jdbc:mysql://localhost:3306/student_management?useSSL=false&serverTimezone=UTC");
    private static final String USER =
            System.getenv().getOrDefault("SMS_DB_USER", "root");
    private static final String PASSWORD =
            System.getenv().getOrDefault("SMS_DB_PASSWORD", "your_password");

    private DBConnection() {}

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}