package PharmacyManagementSystem;

import java.sql.Connection;

public class TestDB {

	public static void main(String[] args) {
        Connection con = Database.getConnection();

        if (con != null) {
            System.out.println("TEST PASSED");
        } else {
            System.out.println("TEST FAILED");
        }
    }	
}
