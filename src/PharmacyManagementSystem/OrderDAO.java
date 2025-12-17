package PharmacyManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class OrderDAO {

    private Connection conn;

    public OrderDAO() {
        conn = new Database().getConnection();
    }

    // =========================
    // CREATE ORDER
    // =========================
    public int createOrder(double totalAmount) {

        String sql = "INSERT INTO orders (total_amount) VALUES (?)";

        try (PreparedStatement ps =
                     conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setDouble(1, totalAmount);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    // =========================
    // ADD ORDER ITEMS
    // =========================
    public void addOrderItems(int orderId, List<OrderItem> items) {

        String sql =
            "INSERT INTO order_items (order_id, med_id, quantity) VALUES (?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            for (OrderItem item : items) {

                ps.setInt(1, orderId);
                ps.setInt(2, item.getMedId());
                ps.setInt(3, item.getQuantity());
                ps.executeUpdate();

                reduceStock(item.getMedId(), item.getQuantity());
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // =========================
    // REDUCE MEDICINE STOCK
    // =========================
    private void reduceStock(int medId, int qty) {

        String sql =
            "UPDATE medicine SET quantity = quantity - ? WHERE med_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, qty);
            ps.setInt(2, medId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // =========================
    // VIEW ALL SALES
    // =========================
    public void viewAllSales() {

        String sql = "SELECT order_id, total_amount, order_date FROM orders";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- ALL SALES REPORT ---");

            double grandTotal = 0;

            while (rs.next()) {

                int id = rs.getInt("order_id");
                double amount = rs.getDouble("total_amount");
                String date = rs.getTimestamp("order_date").toString();

                grandTotal += amount;

                System.out.println(
                    "Order ID: " + id +
                    " | Amount: ₹" + amount +
                    " | Date: " + date
                );
            }

            System.out.println("---------------------------");
            System.out.println("TOTAL SALES: ₹" + grandTotal);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // =========================
    // VIEW DAILY SALES
    // =========================
    public void viewDailySales(String date) {

        String sql =
            "SELECT order_id, total_amount, order_date " +
            "FROM orders WHERE DATE(order_date) = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, date);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- DAILY SALES REPORT (" + date + ") ---");

            double total = 0;

            while (rs.next()) {

                int id = rs.getInt("order_id");
                double amount = rs.getDouble("total_amount");
                String time = rs.getTimestamp("order_date").toString();

                total += amount;

                System.out.println(
                    "Order ID: " + id +
                    " | Amount: ₹" + amount +
                    " | Time: " + time
                );
            }

            System.out.println("---------------------------");
            System.out.println("DAY TOTAL: ₹" + total);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // =========================
    // VIEW MONTHLY SALES
    // =========================
    public void viewMonthlySales(int year, int month) {

        String sql =
            "SELECT DATE(order_date) AS day, SUM(total_amount) AS total " +
            "FROM orders " +
            "WHERE YEAR(order_date) = ? AND MONTH(order_date) = ? " +
            "GROUP BY DATE(order_date)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, year);
            ps.setInt(2, month);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- MONTHLY SALES REPORT (" + year + "-" + month + ") ---");

            double grandTotal = 0;
            boolean found = false;

            while (rs.next()) {
                found = true;
                double dayTotal = rs.getDouble("total");
                grandTotal += dayTotal;

                System.out.println(
                    rs.getDate("day") + " | ₹" + dayTotal
                );
            }

            if (!found) {
                System.out.println("No sales found");
            } else {
                System.out.println("---------------------------");
                System.out.println("MONTH TOTAL: ₹" + grandTotal);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // =========================
    // VIEW YEARLY SALES
    // =========================
    public void viewYearlySales(int year) {

        String sql =
            "SELECT MONTH(order_date) AS month, SUM(total_amount) AS total " +
            "FROM orders " +
            "WHERE YEAR(order_date) = ? " +
            "GROUP BY MONTH(order_date)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, year);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- YEARLY SALES REPORT (" + year + ") ---");

            double grandTotal = 0;
            boolean found = false;

            while (rs.next()) {
                found = true;
                double monthTotal = rs.getDouble("total");
                grandTotal += monthTotal;

                System.out.println(
                    "Month " + rs.getInt("month") + " | ₹" + monthTotal
                );
            }

            if (!found) {
                System.out.println("No sales found");
            } else {
                System.out.println("---------------------------");
                System.out.println("YEAR TOTAL: ₹" + grandTotal);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}



