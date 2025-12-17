package PharmacyManagementSystem;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Order {

    private int id;
    private double totalAmount;
    private LocalDateTime orderDate;

    // Optional (for future expansion)
    private Employee cashier;
    private Employee pharmacist;

    private ArrayList<OrderItem> items;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public Order() {
        items = new ArrayList<>();
        orderDate = LocalDateTime.now();
    }

    // ID
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // TOTAL
    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    // DATE
    public String getOrderDate() {
        return FORMATTER.format(orderDate);
    }

    public LocalDateTime getOrderDateTime() {
        return orderDate;
    }

    public void setOrderDateTime(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    // ITEMS
    public ArrayList<OrderItem> getItems() {
        return items;
    }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    // OPTIONAL STAFF
    public Employee getCashier() {
        return cashier;
    }

    public void setCashier(Employee cashier) {
        this.cashier = cashier;
    }

    public Employee getPharmacist() {
        return pharmacist;
    }

    public void setPharmacist(Employee pharmacist) {
        this.pharmacist = pharmacist;
    }
}

        		
        
        
	

