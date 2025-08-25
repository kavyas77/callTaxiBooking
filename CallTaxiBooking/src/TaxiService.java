import java.util.*;
public class TaxiService {
	private List<Taxi> taxis;
	private int bookingIdCounter;
	
	public TaxiService(int taxiCount) {
		this.taxis = new ArrayList<>();
		for(int i=1;i<=taxiCount;i++) {
			taxis.add(new Taxi(i));
		}
		this.bookingIdCounter = 1;
	}
	public void bookTaxi(int customerId, char pickup, char drop, int pickupTime) {
		Taxi selectedTaxi = null;
		int minDistance = Integer.MAX_VALUE;
		
		for(Taxi taxi : taxis) {
			if(taxi.isAvailable(pickup,  pickupTime)) {
				int distance = Math.abs(taxi.getCurrentLocation() - pickup);
				if(distance < minDistance || (distance == minDistance && taxi.getTotalEarnings() < (selectedTaxi != null ? selectedTaxi.getTotalEarnings():Integer.MAX_VALUE))) {
					selectedTaxi = taxi;
					minDistance = distance;
				}
	
			}
		}
		
		if(selectedTaxi == null) {
			System.out.println("Taxi cannot be selected");
			return;
		}
		
		int tripDistance = Math.abs(pickup-drop)*15;
		int amount = 100 + Math.max(0,  tripDistance - 5)*10;
		int dropTime = pickupTime + Math.abs(pickup - drop);
		
		Booking booking = new Booking(bookingIdCounter++, customerId, pickup, drop, pickupTime, amount, dropTime);
		selectedTaxi.assignBooking(booking);
		
		System.out.println("Taxi can be allotated.\nTaxi-"+selectedTaxi.getTaxiId() + "is allotated");
	}
	
	public void displayTaxiDetails() {
		for(Taxi taxi : taxis) {
			System.out.println("Taxi-" + taxi.getTaxiId() + "Total Earnings: Rs." + taxi.getTotalEarnings());
			System.out.println("BookingId\tCustomerId\tFrom\tTo\tPickupTime\tAmount");
			for(Booking b:taxi.getBookings()) {
				System.out.printf("%d\t\t%d\t\t%c\t%c\t%d\t\t%d\t\t%d\n",
				b.getBookingId(), b.getCustomerId(), b.getPickupPoint(), b.getDropPoint(),
				b.getPickupTime(), b.getDropTime(), b.getAmount());
			}
			System.out.println();
		}
	}

}
