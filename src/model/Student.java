package model;

public class Student {
    private int id;
    private String name;
    private String email;
    private String phone;
    private int year;       // added
    private int deptId;

    public Student(int id, String name, String email, String phone, int year, int deptId) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.year = year;   // added
        this.deptId = deptId;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public int getYear() { return year; }          // added
    public int getDeptId() { return deptId; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setYear(int year) { this.year = year; }      // added
    public void setDeptId(int deptId) { this.deptId = deptId; }

    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", email=" + email + ", phone=" + phone + ", year=" + year + ", deptId=" + deptId + "]";
    }
}
