package menu;

import java.util.*;
import service.*;

public class Menu {

    private static Scanner sc = new Scanner(System.in);

    private static DepartmentService deptService = new DepartmentService();
    private static StudentService studentService = new StudentService();
    private static FacultyService facultyService = new FacultyService();
    private static CourseService courseService = new CourseService();
    private static EnrollmentService enrollService = new EnrollmentService();
    private static AttendanceService attService = new AttendanceService();

    public static void showMainMenu() {
        while (true) {
            System.out.println("\n=== College Management System ===");
            System.out.println("1. Department");
            System.out.println("2. Student");
            System.out.println("3. Faculty");
            System.out.println("4. Course");
            System.out.println("5. Enrollment");
            System.out.println("6. Attendance");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> departmentMenu();
                case 2 -> studentMenu();
                case 3 -> facultyMenu();
                case 4 -> courseMenu();
                case 5 -> enrollmentMenu();
                case 6 -> attendanceMenu();
                case 0 -> { System.out.println("Exiting..."); return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // ----------------- Department Menu -----------------
    private static void departmentMenu() {
        System.out.println("\n--- Department Menu ---");
        System.out.println("1. Add Department");
        System.out.println("2. Update Department");
        System.out.println("3. Delete Department");
        System.out.println("4. List Departments");
        System.out.print("Choice: ");
        int ch = sc.nextInt(); sc.nextLine();

        switch (ch) {
            case 1 -> {
                System.out.print("Department Name: ");
                deptService.addDepartment(sc.nextLine());
            }
            case 2 -> {
                System.out.print("Department ID: ");
                int id = sc.nextInt(); sc.nextLine();
                System.out.print("New Name: ");
                deptService.updateDepartment(id, sc.nextLine());
            }
            case 3 -> {
                System.out.print("Department ID: ");
                deptService.deleteDepartment(sc.nextInt());
            }
            case 4 -> deptService.getAllDepartments().forEach(d ->
                    System.out.println(d.getId() + " - " + d.getName()));
        }
    }

    // ----------------- Student Menu -----------------
    private static void studentMenu() {
        System.out.println("\n--- Student Menu ---");
        System.out.println("1. Add Student");
        System.out.println("2. Update Student");
        System.out.println("3. Delete Student");
        System.out.println("4. List Students");
        System.out.print("Choice: ");
        int ch = sc.nextInt(); sc.nextLine();

        switch (ch) {
            case 1 -> {
                System.out.print("Name: "); String name = sc.nextLine();
                System.out.print("Email: "); String email = sc.nextLine();
                System.out.print("Phone: "); String phone = sc.nextLine();
                System.out.print("Year: "); int year = sc.nextInt();
                System.out.print("Dept ID: "); int deptId = sc.nextInt();
                studentService.addStudent(name, email, phone, year, deptId);
            }
            case 2 -> {
                System.out.print("Student ID: "); int id = sc.nextInt(); sc.nextLine();
                System.out.print("Name: "); String name = sc.nextLine();
                System.out.print("Email: "); String email = sc.nextLine();
                System.out.print("Phone: "); String phone = sc.nextLine();
                System.out.print("Year: "); int year = sc.nextInt();
                System.out.print("Dept ID: "); int deptId = sc.nextInt();
                studentService.updateStudent(id, name, email, phone, year, deptId);
            }
            case 3 -> {
                System.out.print("Student ID: "); studentService.deleteStudent(sc.nextInt());
            }
            case 4 -> studentService.getAllStudents().forEach(s ->
                    System.out.println(s.getId() + " - " + s.getName() + " - Year: " + s.getYear() + " - Dept: " + s.getDeptId()));
        }
    }

    // ----------------- Faculty Menu -----------------
    private static void facultyMenu() {
        System.out.println("\n--- Faculty Menu ---");
        System.out.println("1. Add Faculty");
        System.out.println("2. Update Faculty");
        System.out.println("3. Delete Faculty");
        System.out.println("4. List Faculty");
        System.out.print("Choice: ");
        int ch = sc.nextInt(); sc.nextLine();

        switch (ch) {
            case 1 -> {
                System.out.print("Name: "); String name = sc.nextLine();
                System.out.print("Email: "); String email = sc.nextLine();
                System.out.print("Dept ID: "); int deptId = sc.nextInt();
                facultyService.addFaculty(name, email, deptId);
            }
            case 2 -> {
                System.out.print("Faculty ID: "); int id = sc.nextInt(); sc.nextLine();
                System.out.print("Name: "); String name = sc.nextLine();
                System.out.print("Email: "); String email = sc.nextLine();
                System.out.print("Dept ID: "); int deptId = sc.nextInt();
                facultyService.updateFaculty(id, name, email, deptId);
            }
            case 3 -> {
                System.out.print("Faculty ID: "); facultyService.deleteFaculty(sc.nextInt());
            }
            case 4 -> facultyService.getAllFaculty().forEach(f ->
                    System.out.println(f.getId() + " - " + f.getName() + " - Dept: " + f.getDeptId()));
        }
    }

    // ----------------- Course Menu -----------------
    private static void courseMenu() {
        System.out.println("\n--- Course Menu ---");
        System.out.println("1. Add Course");
        System.out.println("2. Update Course");
        System.out.println("3. Delete Course");
        System.out.println("4. List Courses");
        System.out.print("Choice: ");
        int ch = sc.nextInt(); sc.nextLine();

        switch (ch) {
            case 1 -> {
                System.out.print("Course Name: "); String name = sc.nextLine();
                System.out.print("Dept ID: "); int deptId = sc.nextInt();
                System.out.print("Faculty ID: "); int facId = sc.nextInt(); sc.nextLine();
                courseService.addCourse(name, deptId, facId);
            }
            case 2 -> {
                System.out.print("Course ID: "); int id = sc.nextInt(); sc.nextLine();
                System.out.print("Course Name: "); String name = sc.nextLine();
                System.out.print("Dept ID: "); int deptId = sc.nextInt();
                System.out.print("Faculty ID: "); int facId = sc.nextInt(); sc.nextLine();
                courseService.updateCourse(id, name, deptId, facId);
            }
            case 3 -> {
                System.out.print("Course ID: "); courseService.deleteCourse(sc.nextInt());
            }
            case 4 -> courseService.getAllCourses().forEach(c ->
                    System.out.println(c.getId() + " - " + c.getName() + " - Dept: " + c.getDeptId() + " - Faculty: " + c.getFacultyId())
            );
        }
    }


    // ----------------- Enrollment Menu -----------------
    private static void enrollmentMenu() {
        System.out.println("\n--- Enrollment Menu ---");
        System.out.println("1. Add Enrollment");
        System.out.println("2. Update Enrollment");
        System.out.println("3. Delete Enrollment");
        System.out.println("4. List Enrollments");
        System.out.print("Choice: ");
        int ch = sc.nextInt(); sc.nextLine();

        switch (ch) {
            case 1 -> {
                System.out.print("Student ID: "); int sId = sc.nextInt();
                System.out.print("Course ID: "); int cId = sc.nextInt(); sc.nextLine();
                System.out.print("Semester: "); String sem = sc.nextLine();
                enrollService.addEnrollment(sId, cId, sem);
            }
            case 2 -> {
                System.out.print("Enrollment ID: "); int id = sc.nextInt();
                System.out.print("Student ID: "); int sId = sc.nextInt();
                System.out.print("Course ID: "); int cId = sc.nextInt(); sc.nextLine();
                System.out.print("Semester: "); String sem = sc.nextLine();
                enrollService.updateEnrollment(id, sId, cId, sem);
            }
            case 3 -> {
                System.out.print("Enrollment ID: "); enrollService.deleteEnrollment(sc.nextInt());
            }
            case 4 -> enrollService.getAllEnrollments().forEach(e ->
                    System.out.println(e.getId() + " - Student: " + e.getStudentId() + " - Course: " + e.getCourseId() + " - " + e.getSemester()));
        }
    }

    // ----------------- Attendance Menu -----------------
    private static void attendanceMenu() {
        System.out.println("\n--- Attendance Menu ---");
        System.out.println("1. Add Attendance");
        System.out.println("2. Update Attendance");
        System.out.println("3. Delete Attendance");
        System.out.println("4. List Attendance");
        System.out.print("Choice: ");
        int ch = sc.nextInt(); sc.nextLine();

        switch (ch) {
            case 1 -> {
                System.out.print("Student ID: "); int sId = sc.nextInt();
                System.out.print("Course ID: "); int cId = sc.nextInt(); sc.nextLine();
                System.out.print("Date (yyyy-mm-dd): "); String dateStr = sc.next();
                System.out.print("Status (Present/Absent): "); String status = sc.next();
                attService.addAttendance(sId, cId, java.sql.Date.valueOf(dateStr), status);
            }
            case 2 -> {
                System.out.print("Attendance ID: "); int id = sc.nextInt();
                System.out.print("Student ID: "); int sId = sc.nextInt();
                System.out.print("Course ID: "); int cId = sc.nextInt(); sc.nextLine();
                System.out.print("Date (yyyy-mm-dd): "); String dateStr = sc.next();
                System.out.print("Status (Present/Absent): "); String status = sc.next();
                attService.updateAttendance(id, sId, cId, java.sql.Date.valueOf(dateStr), status);
            }
            case 3 -> {
                System.out.print("Attendance ID: "); attService.deleteAttendance(sc.nextInt());
            }
            case 4 -> attService.getAllAttendance().forEach(a ->
                    System.out.println(a.getId() + " - Student: " + a.getStudentId() + " - Course: " + a.getCourseId() +
                            " - Date: " + a.getDate() + " - Status: " + a.getStatus()));
        }
    }

}
