package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Course;

public class CourseDAO {
    private Connection conn;

    public CourseDAO() {
        conn = util.DBConnection.getConnection();
    }

    public void addCourse(Course course) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO courses(course_name, dept_id, faculty_id) VALUES(?, ?, ?)"
            );
            ps.setString(1, course.getName());
            ps.setInt(2, course.getDeptId());
            ps.setInt(3, course.getFacultyId());
            ps.executeUpdate();
            System.out.println("Course added!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Course> getAllCourses() {
        List<Course> list = new ArrayList<>();
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM courses");
            while (rs.next()) {
                list.add(new Course(
                        rs.getInt("course_id"),
                        rs.getString("course_name"),
                        rs.getInt("dept_id"),
                        rs.getInt("faculty_id")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void updateCourse(Course course) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "UPDATE courses SET course_name=?, dept_id=?, faculty_id=? WHERE course_id=?"
            );
            ps.setString(1, course.getName());
            ps.setInt(2, course.getDeptId());
            ps.setInt(3, course.getFacultyId());
            ps.setInt(4, course.getId());
            ps.executeUpdate();
            System.out.println("Course updated!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void deleteCourse(int id) {
        try {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM courses WHERE course_id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Course deleted!");
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
