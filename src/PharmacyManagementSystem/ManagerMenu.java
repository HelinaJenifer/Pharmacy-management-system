package PharmacyManagementSystem;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class ManagerMenu {

    public static void start(Scanner sc) {

        EmployeeDAO employeeDAO = new EmployeeDAO();
        int choice;

        do {
            System.out.println("\n===== MANAGER MENU =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Back");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // buffer clear

            switch (choice) {

                case 1:
                    addEmployee(sc, employeeDAO);
                    break;

                case 2:
                    employeeDAO.viewEmployees();
                    break;

                case 3:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);
    }

    private static void addEmployee(Scanner sc, EmployeeDAO employeeDAO) {

        System.out.println("\n--- ADD EMPLOYEE ---");

        System.out.print("First Name: ");
        String firstName = sc.nextLine();

        System.out.print("Last Name: ");
        String lastName = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        System.out.print("Salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        System.out.print("Date of Birth (yyyy-mm-dd): ");
        LocalDate dob = LocalDate.parse(sc.nextLine());

        System.out.print("Work Hours: ");
        int workHours = sc.nextInt();
        sc.nextLine();

        System.out.print("Start Time (HH:mm): ");
        LocalTime startTime = LocalTime.parse(sc.nextLine());

        System.out.print("End Time (HH:mm): ");
        LocalTime endTime = LocalTime.parse(sc.nextLine());

        System.out.println("Job Role:");
        System.out.println("1. Manager");
        System.out.println("2. Pharmacist");
        System.out.println("3. Cashier");
        System.out.print("Choose: ");

        int job = sc.nextInt();
        sc.nextLine();
        
        if (job < 1 || job > 3) {
            System.out.println("❌ Invalid job role");
            return;   // exits addEmployee() safely
        }


        Employee e;

        if (job == 1) e = new Manager();
        else if (job == 2) e = new Pharmacist();
        else e = new Cashier();

        e.setFirstName(firstName);
        e.setLastName(lastName);
        e.setEmail(email);
        e.setPhoneNumber(phone);
        e.setPassword(password);
        e.setSalary(salary);
        e.setDateOfBirth(dob);
        e.setWorkHours(workHours);
        e.setStartTime(startTime);
        e.setEndTime(endTime);
        e.setJob(job);

        boolean added = employeeDAO.addEmployee(e);

        if (added) {
            System.out.println("✅ Employee added successfully");
        } else {
            System.out.println("❌ Failed to add employee");
        }
    }
}
