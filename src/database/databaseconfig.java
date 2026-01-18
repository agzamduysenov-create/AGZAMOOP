package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Database configuration and connection management
 * Assignment 3 - Pet Adoption Platform
 */
 class DatabaseConfig {

    // Database connection parameters
    private static final String URL = "jdbc:postgresql://localhost:5432/pet_adoption";
    private static final String USER = "postgres";
    private static final String PASSWORD = "your_password";  // ИЗМЕНИ НА СВОЙ ПАРОЛЬ!

    /**
     * Get database connection
     */
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("PostgreSQL JDBC Driver not found", e);
        }
    }

    /**
     * Test database connection
     */
    public static void testConnection() {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                System.out.println("✓ Database connection successful!");
            }
        } catch (SQLException e) {
            System.err.println("✗ Connection failed: " + e.getMessage());
        }
    }
}