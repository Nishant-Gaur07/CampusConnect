package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Faculty;

public class FacultyDAO {
    private Connection conn;

    public FacultyDAO() {
        conn = util.DBConnection.getConnection();
    }

    public void addFaculty(Faculty faculty) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO faculty(name, email, dept_id) VALUES(?, ?, ?)");
            ps.setString(1, faculty.getName());
            ps.setString(2, faculty.getEmail());
            ps.setInt(3, faculty.getDeptId());
            ps.executeUpdate();
            System.out.println("Faculty added!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Faculty> getAllFaculty() {
        List<Faculty> list = new ArrayList<>();
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM faculty");
            while (rs.next()) {
                list.add(new Faculty(
                        rs.getInt("faculty_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getInt("dept_id")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void updateFaculty(Faculty faculty) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "UPDATE faculty SET name=?, email=?, dept_id=? WHERE faculty_id=?");
            ps.setString(1, faculty.getName());
            ps.setString(2, faculty.getEmail());
            ps.setInt(3, faculty.getDeptId());
            ps.setInt(4, faculty.getId());
            ps.executeUpdate();
            System.out.println("Faculty updated!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void deleteFaculty(int id) {
        try {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM faculty WHERE faculty_id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Faculty deleted!");
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
