package student_management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    // Database credentials
    private static final String URL = "jdbc:postgresql://localhost:5432/student_management";
    private static final String BASE_URL = "jdbc:postgresql://localhost:5432/postgres"; // Default postgres DB
    private static final String USER = "postgres";
    private static final String PASSWORD = "lemon09"; // NOTE: update this to your postgres password

    // Auto-setup database and tables
    public static void setupDatabase() {
        // Step 1: Connect to default 'postgres' database to check/create 'student_management' database
        try (Connection conn = DriverManager.getConnection(BASE_URL, USER, PASSWORD);
             Statement stmt = conn.createStatement()) {
            
            // Check if database exists
            ResultSet rs = stmt.executeQuery("SELECT 1 FROM pg_database WHERE datname = 'student_management'");
            if (!rs.next()) {
                System.out.println("Creating database 'student_management'...");
                stmt.executeUpdate("CREATE DATABASE student_management");
                System.out.println("Database created successfully.");
            }
        } catch (SQLException e) {
            System.err.println("Error setting up database: " + e.getMessage());
        }

        // Step 2: Connect to the 'student_management' database to create the 'students' and 'teachers' tables
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
             
            String createStudentsTableSql = "CREATE TABLE IF NOT EXISTS students (" +
                    "id SERIAL PRIMARY KEY, " +
                    "full_name VARCHAR(100) NOT NULL, " +
                    "email VARCHAR(100) UNIQUE, " +
                    "address VARCHAR(255), " +
                    "phone_number VARCHAR(20), " +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                    ")";
            stmt.executeUpdate(createStudentsTableSql);

            String createTeachersTableSql = "CREATE TABLE IF NOT EXISTS teachers (" +
                    "id SERIAL PRIMARY KEY, " +
                    "full_name VARCHAR(100) NOT NULL, " +
                    "email VARCHAR(100) UNIQUE, " +
                    "department VARCHAR(255), " +
                    "phone_number VARCHAR(20), " +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                    ")";
            stmt.executeUpdate(createTeachersTableSql);
        } catch (SQLException e) {
            System.err.println("Error setting up table: " + e.getMessage());
        }
    }

    public static Connection getConnection() throws SQLException {
        // Explicitly load the PostgreSQL JDBC driver 
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver is missing.");
            e.printStackTrace();
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
