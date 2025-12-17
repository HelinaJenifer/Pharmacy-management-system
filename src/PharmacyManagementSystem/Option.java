 package PharmacyManagementSystem;
 import java.util.Scanner;

public interface Option {
    
	@Override
	abstract String toString();
	
	abstract void oper(Database database, Scanner s, Employee e );
}

