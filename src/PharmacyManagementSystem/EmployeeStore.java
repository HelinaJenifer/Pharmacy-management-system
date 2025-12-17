package PharmacyManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class EmployeeStore {

    public static List<Employee> employees = new ArrayList<>();

    // ADD employee
    public static void add(Employee e) {
        employees.add(e);
    }

    // LOGIN
    public static Employee login(String email, String password) {
        for (Employee e : employees) {
            if (e.getEmail().equals(email) &&
                e.getPassword().equals(password)) {
                return e;
            }
        }
        return null;
    }
}

