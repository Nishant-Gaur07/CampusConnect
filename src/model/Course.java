package model;

public class Course {
    private int id;
    private String name;
    private int deptId;
    private int facultyId;

    public Course(int id, String name, int deptId, int facultyId) {
        this.id = id;
        this.name = name;
        this.deptId = deptId;
        this.facultyId = facultyId;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getDeptId() { return deptId; }
    public int getFacultyId() { return facultyId; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setDeptId(int deptId) { this.deptId = deptId; }
    public void setFacultyId(int facultyId) { this.facultyId = facultyId; }

    @Override
    public String toString() {
        return "Course [id=" + id + ", name=" + name + ", deptId=" + deptId + ", facultyId=" + facultyId + "]";
    }
}
