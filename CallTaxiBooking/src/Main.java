import java.util.Scanner;	
public class Main {

	public static void main(String[] args) {
		TaxiService service = new TaxiService(4);
		Scanner sc = new Scanner(System.in);
		while(true) {
			System.out.println("1.Book Taxi");
			System.out.println("2. Display Taxi Details");
			System.out.println("3. Exit");
			System.out.println("Enter you choice:");
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1:
				System.out.println("Customer ID: ");
				int customerId = sc.nextInt();
				System.out.println("Pickup Point (A-F): ");
				char pickup = sc.next().toUpperCase().charAt(0);
				System.out.println("Drop Point (A-F): ");
				char drop = sc.next().toUpperCase().charAt(0);
				System.out.println("Pickup Time (in hourse): ");
				int pickupTime = sc.nextInt();
				
				service.bookTaxi(customerId,  pickup,  drop,  pickupTime);
				break;
				
			case 2:
				service.displayTaxiDetails();
				break;
				
			case 3:
				System.out.println("Exiting...");
				return;
				
			default:
				System.out.println("Invalid choice. Try again.");
				
			}
		}
		

	}

}
