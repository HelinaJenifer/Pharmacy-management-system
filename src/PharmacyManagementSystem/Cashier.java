package PharmacyManagementSystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Cashier extends Employee {

    private MedicineDAO medicineDAO = new MedicineDAO();
    private OrderDAO orderDAO = new OrderDAO();

    public Cashier() {
        this.job = 3; // Cashier role
    }

    public void startBilling(Scanner sc) {

        List<OrderItem> cart = new ArrayList<>();

        while (true) {

            System.out.println("\n--- MEDICINE LIST ---");
            medicineDAO.viewMedicines();

            // 🔔 SHOW ALERTS DURING BILLING
            medicineDAO.viewLowStock();
            medicineDAO.viewExpiryAlerts();

            System.out.println("\nOptions:");
            System.out.println("1. Add Medicine");
            System.out.println("2. Remove Medicine");
            System.out.println("3. Preview Bill");
            System.out.println("0. Checkout");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addMedicineToCart(sc, cart);
                case 2 -> removeMedicineFromCart(sc, cart);
                case 3 -> previewBill(cart);
                case 0 -> {
                    checkout(cart);
                    return;
                }
                default -> System.out.println("❌ Invalid option");
            }
        }
    }

    // ================= ADD ITEM =================
    private void addMedicineToCart(Scanner sc, List<OrderItem> cart) {

        System.out.print("Enter Medicine ID: ");
        int medId = sc.nextInt();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();
        sc.nextLine();

        // stock + expiry check
        if (!medicineDAO.isStockAvailable(medId, qty)) {
            System.out.println("❌ Insufficient stock or medicine expired");
            return;
        }

        double price = medicineDAO.getMedicinePrice(medId);
        String name = medicineDAO.getMedicineName(medId);

        cart.add(new OrderItem(medId, name, qty, price));
        System.out.println("✅ Item added to bill");
    }

    // ================= REMOVE ITEM =================
    private void removeMedicineFromCart(Scanner sc, List<OrderItem> cart) {

        if (cart.isEmpty()) {
            System.out.println("❌ Cart is empty");
            return;
        }

        previewBill(cart);

        System.out.print("Enter Medicine ID to remove: ");
        int removeId = sc.nextInt();
        sc.nextLine();

        boolean removed = cart.removeIf(item -> item.getMedId() == removeId);

        System.out.println(removed ? "🗑 Item removed" : "❌ Item not found");
    }

    // ================= PREVIEW BILL =================
    private void previewBill(List<OrderItem> cart) {

        System.out.println("\n--- BILL PREVIEW ---");

        double total = 0;

        for (OrderItem item : cart) {
            System.out.println(
                item.getMedName() +
                " | Qty: " + item.getQuantity() +
                " | ₹" + item.getTotal()
            );
            total += item.getTotal();
        }

        System.out.println("---------------------");
        System.out.println("TOTAL: ₹" + total);
    }

    // ================= CHECKOUT =================
    private void checkout(List<OrderItem> cart) {

        if (cart.isEmpty()) {
            System.out.println("❌ No items to checkout");
            return;
        }

        double total = cart.stream().mapToDouble(OrderItem::getTotal).sum();

        int orderId = orderDAO.createOrder(total);
        orderDAO.addOrderItems(orderId, cart); // stock reduced HERE

        System.out.println("\n✅ Order completed successfully!");
        System.out.println("🧾 Order ID: " + orderId);
        System.out.println("💰 Total Amount: ₹" + total);
    }
}






	
	

