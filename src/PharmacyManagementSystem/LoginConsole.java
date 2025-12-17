package PharmacyManagementSystem;

import java.util.Scanner;

public class LoginConsole {

    public static Employee login(Scanner sc) {

        System.out.println("\n--- LOGIN ---");

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        Employee emp = EmployeeStore.login(email, password);

        if (emp == null) {
            System.out.println("❌ Invalid credentials");
        } else {
            System.out.println("✅ Login successful: " + emp.getFirstName());
        }

        return emp;
    }
}
