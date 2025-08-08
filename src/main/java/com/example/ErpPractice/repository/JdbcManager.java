package com.example.ErpPractice.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.stereotype.Component;

@Component
public class JdbcManager {
	private static final String dbUrl = "jdbc:mysql://localhost:3306/erp_practice";
    private static final String dbUsername = "root";
    private static final String dbPassword = "admin@123456789";

	    public static Connection getConnection() throws SQLException {
	        return DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
	    }
}
