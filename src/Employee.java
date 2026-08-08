public class Employee {
    private String employeeId;
    private String name;
    private String password;
    private String role;

    public Employee(String employeeId, String name, String password, String role) {
        this.employeeId = employeeId;
        this.name = name;
        this.password = password;
        this.role = role;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
