package service;

import java.util.List;
import java.util.Date;
import dao.AttendanceDAO;
import model.Attendance;

public class AttendanceService {
    private AttendanceDAO dao = new AttendanceDAO();

    public void addAttendance(int studentId, int courseId, Date date, String present) {
        Attendance att = new Attendance(0, studentId, courseId, date, present);
        dao.addAttendance(att);
    }

    public void updateAttendance(int id, int studentId, int courseId, Date date, String present) {
        Attendance att = new Attendance(id, studentId, courseId, date, present);
        dao.updateAttendance(att);
    }

    public void deleteAttendance(int id) {
        dao.deleteAttendance(id);
    }

    public List<Attendance> getAllAttendance() {
        return dao.getAllAttendance();
    }
}
