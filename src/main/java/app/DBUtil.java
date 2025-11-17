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
        String u = System.getenv("DB_USER");
        String p = System.getenv("DB_PASSWORD");
        USER = (u != null && !u.isEmpty()) ? u : "root";
        PASSWORD = (p != null && !p.isEmpty()) ? p : "password"; // default placeholder
    }

    public static Connection getConnection() throws SQLException {
        String url = String.format("jdbc:mysql://%s:%d/%s?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                HOST, PORT, DATABASE);
        return DriverManager.getConnection(url, USER, PASSWORD);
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

        try (Connection conn = DriverManager.getConnection(url, USER, PASSWORD);
             java.sql.Statement stmt = conn.createStatement()) {
            stmt.execute(createDb);
            stmt.execute(useDb);
            stmt.execute(createTable);
        } catch (SQLException e) {
            System.err.println("Failed to initialize database: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
