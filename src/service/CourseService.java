package service;
import java.util.List;
import dao.CourseDAO;
import model.Course;
public class CourseService {
    private CourseDAO dao = new CourseDAO();
    public void addCourse(String name, int deptId, int facultyId) {
        Course course = new Course(0, name, deptId, facultyId);
        dao.addCourse(course);
    }
    public void updateCourse(int id, String name, int deptId, int facultyId) {
        Course course = new Course(id, name, deptId, facultyId);
        dao.updateCourse(course);
    }
    public void deleteCourse(int id) {
        dao.deleteCourse(id);
    }
    public List<Course> getAllCourses() {
        return dao.getAllCourses();
    }
}