package utils;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DatabaseConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/student_course";
    private static final String USER = "postgres";
    private static final String PASSWORD = "12345678";
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    public static void initDatabase() {
        try (Connection conn = getConnection()) {
            conn.createStatement().execute(
                    "CREATE TABLE IF NOT EXISTS students (" +
                            "id SERIAL PRIMARY KEY, " +
                            "name VARCHAR(100) NOT NULL, " +
                            "email VARCHAR(100) NOT NULL UNIQUE);"
            );
            conn.createStatement().execute(
                    "CREATE TABLE IF NOT EXISTS courses (" +
                            "id SERIAL PRIMARY KEY, " +
                            "name VARCHAR(100) NOT NULL, " +
                            "credits INT NOT NULL);"
            );
            conn.createStatement().execute(
                    "CREATE TABLE IF NOT EXISTS enrollments (" +
                            "id SERIAL PRIMARY KEY, " +
                            "student_id INT NOT NULL REFERENCES students(id), " +
                            "course_id INT NOT NULL REFERENCES courses(id), " +
                            "UNIQUE(student_id, course_id));"
            );
            System.out.println("Database initialized successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to initialize database", e);
        }
    }
}