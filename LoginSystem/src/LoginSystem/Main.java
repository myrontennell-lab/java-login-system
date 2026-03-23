package LoginSystem;
import java.util.Scanner;

	public class Main {

	    public static void main(String[] args) {

	        Scanner scanner = new Scanner(System.in);
	        AuthSystem auth = new AuthSystem();

	        while (true) {

	            System.out.println("\n==============================");
	            System.out.println("   SECURE LOGIN SYSTEM");
	            System.out.println("==============================");
	            System.out.println("1. Register");
	            System.out.println("2. Login");
	            System.out.println("3. View Logs");
	            System.out.println("4. Exit");
	            System.out.println("==============================");
	            System.out.print("Select option: ");

	            int choice = scanner.nextInt();
	            scanner.nextLine();

	            if (choice == 1) {
	                System.out.print("Username: ");
	                String user = scanner.nextLine();

	                System.out.print("Password: ");
	                String pass = scanner.nextLine();

	                auth.register(user, pass);

	            } else if (choice == 2) {
	                System.out.print("Username: ");
	                String user = scanner.nextLine();

	                System.out.print("Password: ");
	                String pass = scanner.nextLine();

	                if (auth.login(user, pass)) {
	                    System.out.println("✅ Login successful!");
	                } else {
	                    System.out.println("❌ Login failed.");
	                }

	            } else if (choice == 3) {
	                auth.viewLogs();

	            } else if (choice == 4) {
	                System.out.println("Goodbye!");
	                break;
	            }

	            System.out.println("\nPress Enter to continue...");
	            scanner.nextLine();
	        }
	    }
	}