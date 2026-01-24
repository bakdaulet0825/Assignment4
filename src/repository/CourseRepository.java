package repository;
import model.Course;
import utils.DatabaseConnection;
import exception.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class CourseRepository {
    public void create(Course course) {
        String sql = "INSERT INTO courses(name, credits) VALUES(?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, course.getName());
            stmt.setInt(2, course.getCredits());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to create course", e);
        }
    }
    public List<Course> getAll() {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM courses";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while(rs.next()) {
                courses.add(new Course(rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("credits")));
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to fetch courses", e);
        }
        return courses;
    }
    public Course getById(int id) {
        String sql = "SELECT * FROM courses WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if(rs.next()) {
                return new Course(rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("credits"));
            } else {
                throw new ResourceNotFoundException("Course not found with id " + id);
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to fetch course", e);
        }
    }
    public void update(int id, Course course) {
        String sql = "UPDATE courses SET name = ?, credits = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, course.getName());
            stmt.setInt(2, course.getCredits());
            stmt.setInt(3, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to update course", e);
        }
    }
    public void delete(int id) {
        String sql = "DELETE FROM courses WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to delete course", e);
        }
    }
}