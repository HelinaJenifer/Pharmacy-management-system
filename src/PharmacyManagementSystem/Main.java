package PharmacyManagementSystem;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ===== LOGIN =====
        EmployeeDAO employeeDAO = new EmployeeDAO();

        System.out.println("===== EMPLOYEE LOGIN =====");
        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        Employee loggedIn = employeeDAO.login(email, password);

        if (loggedIn == null) {
            System.out.println("❌ Invalid credentials");
            sc.close();
            return;
        }

        System.out.println("\n✅ Welcome " + loggedIn.getFirstName());

        MedicineDAO medicineDAO = new MedicineDAO();
        OrderDAO orderDAO = new OrderDAO();

        int choice;

        // ===== MAIN LOOP =====
        do {
            System.out.println("\n===== PHARMACY MANAGEMENT SYSTEM =====");

            // MANAGER & PHARMACIST
            if (loggedIn.getJob() == 1 || loggedIn.getJob() == 2) {
                System.out.println("1. Add Medicine");
                System.out.println("2. View Medicines");
                System.out.println("3. View Low Stock Medicines");
                System.out.println("4. View Expiry Alerts");
            }

            // CASHIER
            if (loggedIn.getJob() == 3) {
                System.out.println("5. Cashier Billing");
            }

            // MANAGER ONLY
            if (loggedIn.getJob() == 1) {
                System.out.println("6. Sales Report");
                System.out.println("7. Manager Menu");
            }

            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // buffer clear

            switch (choice) {

                // ===== ADD MEDICINE =====
                case 1:
                    if (loggedIn.getJob() == 3) {
                        System.out.println("❌ Access Denied");
                        break;
                    }

                    Medicine m = new Medicine();

                    System.out.print("Medicine Name: ");
                    m.setName(sc.nextLine());

                    System.out.print("Type: ");
                    m.setType(sc.nextLine());

                    System.out.print("Quantity: ");
                    m.setQty(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Manufacture Date (yyyy-mm-dd): ");
                    m.setManufactureDate(sc.nextLine());

                    System.out.print("Expiry Date (yyyy-mm-dd): ");
                    m.setExpiryDate(sc.nextLine());

                    System.out.print("Company: ");
                    m.setCompany(sc.nextLine());

                    System.out.print("Cost: ");
                    m.setCost(sc.nextDouble());

                    medicineDAO.addMedicine(m);
                    System.out.println("✅ Medicine added successfully");
                    break;

                // ===== VIEW MEDICINES =====
                case 2:
                    if (loggedIn.getJob() == 3) {
                        System.out.println("❌ Access Denied");
                        break;
                    }
                    medicineDAO.viewMedicines();
                    break;

                // ===== LOW STOCK =====
                case 3:
                    if (loggedIn.getJob() == 3) {
                        System.out.println("❌ Access Denied");
                        break;
                    }
                    medicineDAO.viewLowStock();
                    break;

                // ===== EXPIRY ALERT =====
                case 4:
                    if (loggedIn.getJob() == 3) {
                        System.out.println("❌ Access Denied");
                        break;
                    }
                    medicineDAO.viewExpiryAlerts();
                    break;

                // ===== CASHIER BILLING =====
                case 5:
                    if (loggedIn.getJob() != 3) {
                        System.out.println("❌ Cashier only");
                        break;
                    }
                    new Cashier().startBilling(sc);
                    break;

                // ===== SALES REPORT =====
                case 6:
                    if (loggedIn.getJob() != 1) {
                        System.out.println("❌ Manager only");
                        break;
                    }

                    System.out.println("\n1. View All Sales");
                    System.out.println("2. View Daily Sales");
                    System.out.print("Enter choice: ");

                    int reportChoice = sc.nextInt();
                    sc.nextLine();

                    if (reportChoice == 1) {
                        orderDAO.viewAllSales();
                    } else if (reportChoice == 2) {
                        System.out.print("Enter date (yyyy-mm-dd): ");
                        orderDAO.viewDailySales(sc.nextLine());
                    } else {
                        System.out.println("❌ Invalid option");
                    }
                    break;

                // ===== MANAGER MENU =====
                case 7:
                    if (loggedIn.getJob() != 1) {
                        System.out.println("❌ Manager only");
                        break;
                    }
                    ManagerMenu.start(sc);
                    break;

                // ===== EXIT =====
                case 0:
                    System.out.println("👋 Exiting system...");
                    break;

                default:
                    System.out.println("❌ Invalid choice");
            }

        } while (choice != 0);

        sc.close();
    }
}



