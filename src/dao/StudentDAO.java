package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Student;

public class StudentDAO {
    private Connection conn;

    public StudentDAO() {
        conn = util.DBConnection.getConnection();
    }

    public void addStudent(Student student) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO students(name, email, phone, year, dept_id) VALUES(?, ?, ?, ?, ?)"
            );
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getPhone());
            ps.setInt(4, student.getYear());
            ps.setInt(5, student.getDeptId());
            ps.executeUpdate();
            System.out.println("Student added!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");
            while (rs.next()) {
                list.add(new Student(
                        rs.getInt("student_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getInt("year"),
                        rs.getInt("dept_id")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void updateStudent(Student student) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "UPDATE students SET name=?, email=?, phone=?, year=?, dept_id=? WHERE student_id=?"
            );
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getPhone());
            ps.setInt(4, student.getYear());
            ps.setInt(5, student.getDeptId());
            ps.setInt(6, student.getId());
            ps.executeUpdate();
            System.out.println("Student updated!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void deleteStudent(int id) {
        try {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM students WHERE student_id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Student deleted!");
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
