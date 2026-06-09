package model;

public class Admin extends Person {
    private String department;

    public Admin(String id, String name, String department) {
        super(id, name, Role.ADMIN);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Admin{" +
                "id='" + getId() + '\'' +
                ", name='" + getName() + '\'' +
                ", role=" + getRole() +
                ", department='" + department + '\'' +
                '}';
    }
}
