package app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    // Edit these constants for your environment
    public static final String HOST = "localhost";
    public static final int PORT = 3306;
    public static final String DATABASE = "student_submissions_db";
    // Credentials are read from environment variables for safety.
    // Set DB_USER and DB_PASSWORD in your environment before running, e.g.: 
    // export DB_USER=root
    // export DB_PASSWORD=your_local_password
    public static String USER;
    public static String PASSWORD;

    static {
        // Load MySQL JDBC driver explicitly
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("MySQL JDBC Driver loaded successfully");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        }
        
        String u = System.getenv("DB_USER");
        String p = System.getenv("DB_PASSWORD");
        USER = (u != null && !u.isEmpty()) ? u : "root";
        PASSWORD = (p != null && !p.isEmpty()) ? p : ""; // empty default for local MySQL
        
        System.out.println("Database Configuration:");
        System.out.println("Host: " + HOST);
        System.out.println("Port: " + PORT);
        System.out.println("Database: " + DATABASE);
        System.out.println("User: " + USER);
    }

    public static Connection getConnection() throws SQLException {
        String url = String.format("jdbc:mysql://%s:%d/%s?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                HOST, PORT, DATABASE);
        try {
            System.out.println("Attempting to connect to: " + url);
            Connection conn = DriverManager.getConnection(url, USER, PASSWORD);
            System.out.println("Connection successful!");
            return conn;
        } catch (SQLException e) {
            System.err.println("Failed to connect to database!");
            System.err.println("URL: " + url);
            System.err.println("User: " + USER);
            System.err.println("Error: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Initialize the database and table if they do not exist.
     * This connects to the server (without selecting a database), creates the database and table.
     */
    public static void initializeDatabase() {
        String url = String.format("jdbc:mysql://%s:%d/?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                HOST, PORT);
        String createDb = String.format("CREATE DATABASE IF NOT EXISTS %s CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;", DATABASE);
        String useDb = String.format("USE %s;", DATABASE);
        String createTable = "CREATE TABLE IF NOT EXISTS submissions (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "name VARCHAR(100) NOT NULL, " +
                "project_title VARCHAR(255) NOT NULL, " +
                "submission_date VARCHAR(20) NOT NULL, " +
                "status VARCHAR(50) NOT NULL DEFAULT 'Submitted'" +
                ");";

        System.out.println("Initializing database...");
        try (Connection conn = DriverManager.getConnection(url, USER, PASSWORD);
             java.sql.Statement stmt = conn.createStatement()) {
            System.out.println("Creating database if not exists...");
            stmt.execute(createDb);
            System.out.println("Using database: " + DATABASE);
            stmt.execute(useDb);
            System.out.println("Creating submissions table if not exists...");
            stmt.execute(createTable);
            System.out.println("Database initialized successfully!");
        } catch (SQLException e) {
            System.err.println("Failed to initialize database: " + e.getMessage());
            System.err.println("URL: " + url);
            System.err.println("User: " + USER);
            e.printStackTrace();
        }
    }
    
    /**
     * Test database connection
     */
    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("Connection test failed: " + e.getMessage());
            return false;
        }
    }
}
