package service;

import java.util.List;
import dao.StudentDAO;
import model.Student;

public class StudentService {
    private StudentDAO dao = new StudentDAO();

    // Add a new student
    public void addStudent(String name, String email, String phone, int year, int deptId) {
        Student student = new Student(0, name, email, phone, year, deptId); // 0 for auto-generated ID
        dao.addStudent(student);
    }

    // Update existing student
    public void updateStudent(int id, String name, String email, String phone, int year, int deptId) {
        Student student = new Student(id, name, email, phone, year, deptId);
        dao.updateStudent(student);
    }

    // Delete a student by ID
    public void deleteStudent(int id) {
        dao.deleteStudent(id);
    }

    // Get list of all students
    public List<Student> getAllStudents() {
        return dao.getAllStudents();
    }
}
