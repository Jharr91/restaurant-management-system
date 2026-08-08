import java.util.List;

public class Login {

    public static Employee login(String employeeId, String password) {
        List<Employee> employees = FileManager.loadEmployees();

        for (Employee e : employees) {
            if (e.getEmployeeId().equals(employeeId) &&
                e.getPassword().equals(password)) {
                return e; // success
            }
        }

        return null; // failed login
    }
}