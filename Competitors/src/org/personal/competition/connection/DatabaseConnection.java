package org.personal.competition.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * The DatabaseConnection class provides a method to establish a connection to the MySQL database.
 * It uses JDBC to connect to a database using the provided URL, username, and password.
 */
public class DatabaseConnection {
    
    // MySQL URL, user, and password
    private static final String URL = "jdbc:mysql://localhost:3306/CompetitionDB"; // Update if needed
    private static final String USER = "root"; 
    private static final String PASSWORD = ""; 
    
    /**
     * Establishes a connection to the MySQL database.
     * 
     * @return A Connection object representing the database connection.
     * @throws SQLException If there is an error when establishing the connection.
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Attempt to establish the connection
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connection successful!");
            return conn;
        } catch (SQLException e) {
            // Catch any SQL exceptions and print them
            System.err.println("Connection failed! Check the database configurations.");
            e.printStackTrace();
            throw e; // Re-throw the exception to handle it upstream if necessary
        }
    }
}
