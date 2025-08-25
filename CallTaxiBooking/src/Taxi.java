import java.util.*;
public class Taxi {
	private int taxiId;
	private char currentLocation;
	private int freeTime;
	private int totalEarnings;
	private List<Booking> bookings;
	
	public Taxi(int id) {
		this.taxiId = id;
		this.currentLocation = 'A';
		this.freeTime = 0;
		this.totalEarnings = 0;
		this.bookings = new ArrayList<>();
	}
	public boolean isAvailable(char pickupPoint, int pickupTime) {
		int timeToReach = Math.abs(currentLocation - pickupPoint);
		return freeTime + timeToReach <= pickupTime;
	}
	
	public void assignBooking(Booking booking) {
		bookings.add(booking);
		totalEarnings += booking.getAmount();
		currentLocation = booking.getDropPoint();
		freeTime = booking.getDropTime();
	}
	public int getTaxiId() {
		return taxiId;
	}
	public int getTotalEarnings() {
		return totalEarnings;
	}
	public char getCurrentLocation() {
		return currentLocation;
	}
	public int getFreeTime() {
		return freeTime;
	}
	public List<Booking> getBookings(){
		return bookings;
	}

}
