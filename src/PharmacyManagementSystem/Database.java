package PharmacyManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

	 private static final String URL =
		        "jdbc:mysql://localhost:3306/pharmacy?useSSL=false&serverTimezone=UTC";

		    private static final String USER = "root";
		    private static final String PASSWORD = "Root"; // <-- confirm this is correct

		    // Method to get database connection
		    public static Connection getConnection() {
		        try {
		            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
		            System.out.println("Database connected successfully!");
		            return con;
		        } catch (SQLException e) {
		            System.out.println("Database connection failed!");
		            e.printStackTrace();
		            return null;
		        }
		    }
}
