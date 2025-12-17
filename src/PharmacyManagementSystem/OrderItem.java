package PharmacyManagementSystem;

public class OrderItem {

    private int medId;
    private String medName;
    private int quantity;
    private double price;

    // Default constructor
    public OrderItem() {}

    // Parameterized constructor
    public OrderItem(int medId, String medName, int quantity, double price) {
        this.medId = medId;
        this.medName = medName;
        this.quantity = quantity;
        this.price = price;
    }

    public int getMedId() {
        return medId;
    }

    public void setMedId(int medId) {
        this.medId = medId;
    }

    public String getMedName() {
        return medName;
    }

    public void setMedName(String medName) {
        this.medName = medName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Total price of this item
    public double getTotal() {
        return quantity * price;
    }
}


