package app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    // Edit these constants for your environment
    public static final String HOST = "localhost";
    public static final int PORT = 3306;
    public static final String DATABASE = "student_submissions_db";
    public static final String USER = "root";
    public static final String PASSWORD = "password";

    public static Connection getConnection() throws SQLException {
        String url = String.format("jdbc:mysql://%s:%d/%s?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                HOST, PORT, DATABASE);
        return DriverManager.getConnection(url, USER, PASSWORD);
    }
}
