package service;

import java.util.List;
import dao.FacultyDAO;
import model.Faculty;

public class FacultyService {
    private FacultyDAO dao = new FacultyDAO();

    public void addFaculty(String name, String email, int deptId) {
        Faculty faculty = new Faculty(0, name, email, deptId);
        dao.addFaculty(faculty);
    }

    public void updateFaculty(int id, String name, String email, int deptId) {
        Faculty faculty = new Faculty(id, name, email, deptId);
        dao.updateFaculty(faculty);
    }

    public void deleteFaculty(int id) {
        dao.deleteFaculty(id);
    }

    public List<Faculty> getAllFaculty() {
        return dao.getAllFaculty();
    }
}
