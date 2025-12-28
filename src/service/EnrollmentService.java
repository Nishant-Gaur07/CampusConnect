package service;

import java.util.List;
import dao.EnrollmentDAO;
import model.Enrollment;

public class EnrollmentService {
    private EnrollmentDAO dao = new EnrollmentDAO();

    public void addEnrollment(int studentId, int courseId, String semester) {
        Enrollment enroll = new Enrollment(0, studentId, courseId, semester);
        dao.addEnrollment(enroll);
    }

    public void updateEnrollment(int id, int studentId, int courseId, String semester) {
        Enrollment enroll = new Enrollment(id, studentId, courseId, semester);
        dao.updateEnrollment(enroll);
    }

    public void deleteEnrollment(int id) {
        dao.deleteEnrollment(id);
    }

    public List<Enrollment> getAllEnrollments() {
        return dao.getAllEnrollments();
    }
}
