
public class Booking {
	private int bookingId;
	private int customerId;
	private char pickupPoint;
	private char dropPoint;
	private int pickupTime;
	private int dropTime;
	private int amount;
	
	public Booking(int bookingId, int customerId, char pickupPoint, char dropPoint, int pickupTime, int amount, int dropTime) {
		this.bookingId = bookingId;
		this.customerId = customerId;
		this.pickupPoint = pickupPoint;
		this.dropPoint = dropPoint;
		this.pickupTime = pickupTime;
		this.amount = amount;
		this.dropTime = dropTime;	
	}
	public int getBookingId() {
		return bookingId;
	}
	public int getCustomerId() {
		return customerId;
	}
	public char getPickupPoint() {
		return pickupPoint;
	}
	public char getDropPoint() {
		return dropPoint;
	}
	public int getPickupTime() {
		return pickupTime;
	}
	public int getDropTime() {
		return dropTime;
	}
	public int getAmount() {
		return amount;
	}

}
