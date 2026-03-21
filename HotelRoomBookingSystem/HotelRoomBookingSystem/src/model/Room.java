package model;

public class Room {
	private int roomId;
    private String roomtype;
    private double price;


public Room(int id,String roomtype,double price) {
	this.roomId=id;
	this.roomtype=roomtype;
	this.price=price;
}

    public int getRoomId() {
        return roomId;
    }

    public String getType() {
        return roomtype;
    }

    public double getPrice() {
        return price;
    }


}
