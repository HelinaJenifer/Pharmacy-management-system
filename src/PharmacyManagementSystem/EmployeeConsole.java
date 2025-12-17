package PharmacyManagementSystem;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class EmployeeConsole {

    public static void addEmployee(Scanner sc) {

        System.out.println("\n--- ADD EMPLOYEE ---");
        System.out.println("1. Manager");
        System.out.println("2. Pharmacist");
        System.out.println("3. Cashier");
        System.out.print("Select role: ");

        int role = sc.nextInt();
        sc.nextLine();

        Employee emp;

        switch (role) {
            case 1:
                emp = new Manager();
                emp.setJob(1);
                break;
            case 2:
                emp = new Pharmacist();
                emp.setJob(2);
                break;
            case 3:
                emp = new Cashier();
                emp.setJob(3);
                break;
            default:
                System.out.println("Invalid role!");
                return;
        }

        System.out.print("First Name: ");
        emp.setFirstName(sc.nextLine());

        System.out.print("Last Name: ");
        emp.setLastName(sc.nextLine());

        System.out.print("Email: ");
        emp.setEmail(sc.nextLine());

        System.out.print("Password: ");
        emp.setPassword(sc.nextLine());

        System.out.print("Phone: ");
        emp.setPhoneNumber(sc.nextLine());

        System.out.print("Salary: ");
        emp.setSalary(sc.nextDouble());
        sc.nextLine();

        System.out.print("DOB (yyyy-mm-dd): ");
        emp.setDateOfBirth(LocalDate.parse(sc.nextLine()));

        System.out.print("Work Hours: ");
        emp.setWorkHours(sc.nextInt());
        sc.nextLine();

        System.out.print("Start Time (HH:mm): ");
        emp.setStartTime(LocalTime.parse(sc.nextLine()));

        System.out.print("End Time (HH:mm): ");
        emp.setEndTime(LocalTime.parse(sc.nextLine()));

        EmployeeStore.add(emp);

        System.out.println("✅ Employee added successfully");
    }
}

