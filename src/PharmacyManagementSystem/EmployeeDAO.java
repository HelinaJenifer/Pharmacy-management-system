package PharmacyManagementSystem;

import java.sql.*;

public class EmployeeDAO {

    private Connection conn;

    public EmployeeDAO() {
        conn = new Database().getConnection();
    }

    // ADD EMPLOYEE
    public boolean addEmployee(Employee e) {

        String sql = "INSERT INTO employees " +
                "(first_name, last_name, email, phone_number, password, salary, " +
                "date_of_birth, work_hours, start_time, end_time, job) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, e.getFirstName());
            ps.setString(2, e.getLastName());
            ps.setString(3, e.getEmail());
            ps.setString(4, e.getPhoneNumber());
            ps.setString(5, e.getPassword());
            ps.setDouble(6, e.getSalary());
            ps.setDate(7, Date.valueOf(e.getDateOfBirth()));
            ps.setInt(8, e.getWorkHours());
            ps.setTime(9, Time.valueOf(e.getStartTime()));
            ps.setTime(10, Time.valueOf(e.getEndTime()));
            ps.setInt(11, e.getJob());

            ps.executeUpdate();
            return true;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // VIEW EMPLOYEES
    public void viewEmployees() {

        String sql = "SELECT id, first_name, last_name, job FROM employees";

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n--- EMPLOYEES ---");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("first_name") + " " +
                        rs.getString("last_name") + " | Job: " +
                        rs.getInt("job")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public Employee login(String email, String password) {

        String sql = "SELECT * FROM employees WHERE email = ? AND password = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                int job = rs.getInt("job");
                Employee emp;

                // Create object based on role
                if (job == 1) {
                    emp = new Manager();
                } else if (job == 2) {
                    emp = new Pharmacist();
                } else if (job == 3) {
                    emp = new Cashier();
                } else {
                    return null;
                }

                // Fill common data
                emp.setId(rs.getInt("id"));
                emp.setFirstName(rs.getString("first_name"));
                emp.setLastName(rs.getString("last_name"));
                emp.setEmail(rs.getString("email"));
                emp.setPhoneNumber(rs.getString("phone_number"));
                emp.setSalary(rs.getDouble("salary"));
                emp.setJob(job);

                return emp;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null; // login failed
    }

}


