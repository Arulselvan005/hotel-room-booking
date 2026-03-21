package model;

public class Booking {
	private int bookingId;
	private int roomId;
    private String customerName;
    private int days;

  public Booking(int rId,String custname,int days) {
	  this.roomId=rId;
	  this.customerName=custname;
	  this.days=days;
  }

  public int getBookingId() {
      return bookingId;
  }

    public int getRoomId() {
        return roomId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getDays() {
        return days;
    }

}
