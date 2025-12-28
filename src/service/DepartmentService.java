package service;

import java.util.List;
import dao.DepartmentDAO;
import model.Department;

public class DepartmentService { // public is correct
    private DepartmentDAO deptDAO = new DepartmentDAO();

    public void addDepartment(String name) {
        deptDAO.addDepartment(new Department(0, name));
    }

    public void updateDepartment(int id, String name) {
        deptDAO.updateDepartment(new Department(id, name));
    }

    public void deleteDepartment(int id) {
        deptDAO.deleteDepartment(id);
    }

    public List<Department> getAllDepartments() {
        return deptDAO.getAllDepartments();
    }
}
