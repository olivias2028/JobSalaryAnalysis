package com.example.jobsalaryanalysis;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnector {
    // Points directly to the local salary.db file in your project folder
    private static final String URL = "jdbc:sqlite:working_job_salary.db";
    public static Connection getConnection() {
        try {
            // SQLite automatically handles the driver connection here
            return DriverManager.getConnection(URL);
        } catch (SQLException e) {
            System.out.println("❌ Database Connection Failed: " + e.getMessage());
            return null;
        }
    }
}