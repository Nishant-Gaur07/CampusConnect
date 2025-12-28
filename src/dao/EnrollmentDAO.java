package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Enrollment;

public class EnrollmentDAO {
    private Connection conn;

    public EnrollmentDAO() {
        conn = util.DBConnection.getConnection();
    }

    public void addEnrollment(Enrollment enroll) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO enrollments(student_id, course_id, semester) VALUES(?, ?, ?)");
            ps.setInt(1, enroll.getStudentId());
            ps.setInt(2, enroll.getCourseId());
            ps.setString(3, enroll.getSemester());
            ps.executeUpdate();
            System.out.println("Enrollment added!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Enrollment> getAllEnrollments() {
        List<Enrollment> list = new ArrayList<>();
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM enrollments");
            while (rs.next()) {
                list.add(new Enrollment(
                        rs.getInt("enrollment_id"),
                        rs.getInt("student_id"),
                        rs.getInt("course_id"),
                        rs.getString("semester")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void updateEnrollment(Enrollment enroll) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "UPDATE enrollments SET student_id=?, course_id=?, semester=? WHERE enrollment_id=?");
            ps.setInt(1, enroll.getStudentId());
            ps.setInt(2, enroll.getCourseId());
            ps.setString(3, enroll.getSemester());
            ps.setInt(4, enroll.getId());
            ps.executeUpdate();
            System.out.println("Enrollment updated!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void deleteEnrollment(int id) {
        try {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM enrollments WHERE enrollment_id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Enrollment deleted!");
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
