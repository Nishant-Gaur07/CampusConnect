package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Department;

public class DepartmentDAO {
    private Connection conn;

    public DepartmentDAO() {
        conn = util.DBConnection.getConnection();
    }

    public void addDepartment(Department dept) {
        try {
            PreparedStatement ps = conn.prepareStatement("INSERT INTO departments(dept_name) VALUES(?)");
            ps.setString(1, dept.getName());
            ps.executeUpdate();
            System.out.println("Department added!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Department> getAllDepartments() {
        List<Department> list = new ArrayList<>();
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM departments");
            while (rs.next()) {
                list.add(new Department(
                        rs.getInt("dept_id"),
                        rs.getString("dept_name")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void updateDepartment(Department dept) {
        try {
            PreparedStatement ps = conn.prepareStatement("UPDATE departments SET dept_name=? WHERE dept_id=?");
            ps.setString(1, dept.getName());
            ps.setInt(2, dept.getId());
            ps.executeUpdate();
            System.out.println("Department updated!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void deleteDepartment(int id) {
        try {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM departments WHERE dept_id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Department deleted!");
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
