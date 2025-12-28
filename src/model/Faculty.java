package model;

public class Faculty {
    private int id;
    private String name;
    private String email;
    private int deptId;

    public Faculty(int id, String name, String email, int deptId) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.deptId = deptId;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getDeptId() { return deptId; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setDeptId(int deptId) { this.deptId = deptId; }

    @Override
    public String toString() {
        return "Faculty [id=" + id + ", name=" + name + ", email=" + email + ", deptId=" + deptId + "]";
    }
}
