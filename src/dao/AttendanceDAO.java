package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import model.Attendance;
import util.DBConnection;

public class AttendanceDAO {
    private Connection conn;

    public AttendanceDAO() {
        conn = DBConnection.getConnection();
    }

    public void addAttendance(Attendance att) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO attendance(student_id, course_id, date, status) VALUES(?, ?, ?, ?)");
            ps.setInt(1, att.getStudentId());
            ps.setInt(2, att.getCourseId());
            ps.setDate(3, new java.sql.Date(att.getDate().getTime()));
            ps.setString(4, att.getStatus()); // changed from boolean to String
            ps.executeUpdate();
            System.out.println("Attendance recorded!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Attendance> getAllAttendance() {
        List<Attendance> list = new ArrayList<>();
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM attendance");
            while (rs.next()) {
                list.add(new Attendance(
                        rs.getInt("attendance_id"), // changed from id
                        rs.getInt("student_id"),
                        rs.getInt("course_id"),
                        rs.getDate("date"),
                        rs.getString("status") // changed from boolean
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void updateAttendance(Attendance att) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "UPDATE attendance SET student_id=?, course_id=?, date=?, status=? WHERE attendance_id=?");
            ps.setInt(1, att.getStudentId());
            ps.setInt(2, att.getCourseId());
            ps.setDate(3, new java.sql.Date(att.getDate().getTime()));
            ps.setString(4, att.getStatus());
            ps.setInt(5, att.getId());
            ps.executeUpdate();
            System.out.println("Attendance updated!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void deleteAttendance(int id) {
        try {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM attendance WHERE attendance_id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Attendance deleted!");
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
