package PharmacyManagementSystem;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Medicine {

    private int id;
    private String name;
    private String type;
    private int qty;
    private LocalDate manufactureDate;
    private LocalDate expiryDate;
    private String company;
    private double cost;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public Medicine() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    // DATABASE-SAFE getters/setters
    public LocalDate getManufactureDate() {
        return manufactureDate;
    }

    public void setManufactureDate(LocalDate manufactureDate) {
        this.manufactureDate = manufactureDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    // UI helper setters
    public void setManufactureDate(String date) {
        this.manufactureDate = LocalDate.parse(date, FORMATTER);
    }

    public void setExpiryDate(String date) {
        this.expiryDate = LocalDate.parse(date, FORMATTER);
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }
}

	


