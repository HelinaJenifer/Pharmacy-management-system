package PharmacyManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

public class MedicineDAO {

    private Connection conn;

    public MedicineDAO() {
        conn = new Database().getConnection();
    }

    // ================= ADD MEDICINE =================
    public boolean addMedicine(Medicine m) {

        String sql =
            "INSERT INTO medicine (med_name, price, quantity, expiry_date, type, manufacture_date, company) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, m.getName());
            ps.setDouble(2, m.getCost());
            ps.setInt(3, m.getQty());

            // expiry date (can be NULL)
            if (m.getExpiryDate() != null)
                ps.setDate(4, Date.valueOf(m.getExpiryDate()));
            else
                ps.setNull(4, java.sql.Types.DATE);

            ps.setString(5, m.getType());

            // manufacture date (can be NULL)
            if (m.getManufactureDate() != null)
                ps.setDate(6, Date.valueOf(m.getManufactureDate()));
            else
                ps.setNull(6, java.sql.Types.DATE);

            ps.setString(7, m.getCompany());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ================= VIEW MEDICINES =================
    public void viewMedicines() {

        String sql = "SELECT * FROM medicine";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- MEDICINE LIST ---");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("med_id") + " | " +
                    rs.getString("med_name") +
                    " | Qty: " + rs.getInt("quantity") +
                    " | ₹" + rs.getDouble("price") +
                    " | Exp: " + rs.getDate("expiry_date")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================= GET PRICE =================
    public double getMedicinePrice(int medId) {

        String sql = "SELECT price FROM medicine WHERE med_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, medId);
            ResultSet rs = ps.executeQuery();

            if (rs.next())
                return rs.getDouble("price");

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    // ================= GET NAME =================
    public String getMedicineName(int medId) {

        String sql = "SELECT med_name FROM medicine WHERE med_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, medId);
            ResultSet rs = ps.executeQuery();

            if (rs.next())
                return rs.getString("med_name");

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return "Unknown";
    }

    // ================= CHECK STOCK (FIXED) =================
    // Allows billing even if expiry_date IS NULL
    public boolean isStockAvailable(int medId, int qty) {

        String sql =
            "SELECT quantity FROM medicine " +
            "WHERE med_id = ? " +
            "AND (expiry_date IS NULL OR expiry_date >= CURDATE())";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, medId);
            ResultSet rs = ps.executeQuery();

            if (rs.next())
                return rs.getInt("quantity") >= qty;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // ================= REDUCE STOCK =================
    public boolean reduceStock(int medId, int qty) {

        String sql =
            "UPDATE medicine " +
            "SET quantity = quantity - ? " +
            "WHERE med_id = ? AND quantity >= ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, qty);
            ps.setInt(2, medId);
            ps.setInt(3, qty);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // ================= LOW STOCK ALERT =================
    public void viewLowStock() {

        String sql =
            "SELECT med_id, med_name, quantity " +
            "FROM medicine WHERE quantity <= 10";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n⚠ LOW STOCK MEDICINES ⚠");

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(
                    "ID: " + rs.getInt("med_id") +
                    " | Name: " + rs.getString("med_name") +
                    " | Qty: " + rs.getInt("quantity")
                );
            }

            if (!found)
                System.out.println("✅ All medicines are sufficiently stocked");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================= EXPIRY ALERT =================
    public void viewExpiryAlerts() {

        String sql =
            "SELECT med_id, med_name, expiry_date " +
            "FROM medicine " +
            "WHERE expiry_date IS NOT NULL " +
            "AND expiry_date <= DATE_ADD(CURDATE(), INTERVAL 30 DAY)";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n⚠ MEDICINE EXPIRY ALERTS ⚠");

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(
                    "ID: " + rs.getInt("med_id") +
                    " | Name: " + rs.getString("med_name") +
                    " | Expiry: " + rs.getDate("expiry_date")
                );
            }

            if (!found)
                System.out.println("✅ No expired or near-expiry medicines");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


