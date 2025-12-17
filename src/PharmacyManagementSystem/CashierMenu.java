package PharmacyManagementSystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CashierMenu {

    private MedicineDAO medicineDAO;
    private OrderDAO orderDAO;

    public CashierMenu() {
        medicineDAO = new MedicineDAO();
        orderDAO = new OrderDAO();
    }

    public void start() {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== CASHIER MENU =====");
            System.out.println("1. View Medicines");
            System.out.println("2. Create Order");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    medicineDAO.viewMedicines();
                    break;

                case 2:
                    createOrder(sc);
                    break;

                case 3:
                    System.out.println("Logging out...");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    private void createOrder(Scanner sc) {

        List<OrderItem> cart = new ArrayList<>();
        double total = 0;

        while (true) {

            System.out.print("Enter Medicine ID (0 to finish): ");
            int medId = sc.nextInt();

            if (medId == 0) break;

            System.out.print("Quantity: ");
            int qty = sc.nextInt();

            double price = medicineDAO.getMedicinePrice(medId);
            total += price * qty;

            OrderItem item = new OrderItem();
            item.setMedId(medId);
            item.setQuantity(qty);

            cart.add(item);
        }

        try {
            int orderId = orderDAO.createOrder(total);
            orderDAO.addOrderItems(orderId, cart);

            System.out.println("\n✅ ORDER SUCCESSFUL");
            System.out.println("Order ID: " + orderId);
            System.out.println("Total Bill: ₹" + total);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

