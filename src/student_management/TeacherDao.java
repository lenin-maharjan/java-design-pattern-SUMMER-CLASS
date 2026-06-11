package student_management;

import java.sql.*;

public class TeacherDao {

    // Insert Teacher Data
    public void addTeacher(Teacher teacher) {
        String sql = "INSERT INTO teachers (full_name, email, department, phone_number) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
             
            pstmt.setString(1, teacher.getFullName());
            pstmt.setString(2, teacher.getEmail());
            pstmt.setString(3, teacher.getDepartment());
            pstmt.setString(4, teacher.getPhoneNumber());
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                System.out.println("Success! Teacher added.");
            }
        } catch (SQLException e) {
            System.err.println("Error adding teacher: " + e.getMessage());
        }
    }

    // Fetch Teacher by ID
    public void getTeacherById(int id) {
        String sql = "SELECT * FROM teachers WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
             
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                System.out.println("\n--- Teacher Details ---");
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("full_name"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Phone: " + rs.getString("phone_number"));
                System.out.println("Created At: " + rs.getTimestamp("created_at"));
                System.out.println("-----------------------");
            } else {
                System.out.println("Teacher with ID " + id + " not found.");
            }
        } catch (SQLException e) {
            System.err.println("Error getting teacher: " + e.getMessage());
        }
    }

    // Delete Teacher by ID
    public void deleteTeacher(int id) {
        String sql = "DELETE FROM teachers WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
             
            pstmt.setInt(1, id);
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                System.out.println("Success! Teacher deleted successfully.");
            } else {
                System.out.println("Teacher with ID " + id + " not found. Deletion failed.");
            }
        } catch (SQLException e) {
            System.err.println("Error deleting teacher: " + e.getMessage());
        }
    }

    // Update Teacher
    public void updateTeacher(int id, Teacher teacher) {
        String sql = "UPDATE teachers SET full_name = ?, email = ?, department = ?, phone_number = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
             
            pstmt.setString(1, teacher.getFullName());
            pstmt.setString(2, teacher.getEmail());
            pstmt.setString(3, teacher.getDepartment());
            pstmt.setString(4, teacher.getPhoneNumber());
            pstmt.setInt(5, id);
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                System.out.println("Success! Teacher updated successfully.");
            } else {
                System.out.println("Teacher with ID " + id + " not found. Update failed.");
            }
        } catch (SQLException e) {
            System.err.println("Error updating teacher: " + e.getMessage());
        }
    }
}
