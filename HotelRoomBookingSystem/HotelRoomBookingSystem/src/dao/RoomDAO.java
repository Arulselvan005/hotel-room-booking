package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Room;

public class RoomDAO {

    public void addRoom(Room room) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO room VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            
            ps.setInt(1, room.getRoomId());
            ps.setString(2, room.getType());
            ps.setDouble(3, room.getPrice());
          
            ps.executeUpdate();

            System.out.println("Room added...");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void getAllRooms() {
    	
    	try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT *FROM room";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();
            System.out.println("Available Room...");
            while(rs.next()) {
            	System.out.println(rs.getInt("roomId")+"  "+rs.getString("roomType")+"  "+rs.getDouble("price"));
            }
    	}catch(Exception e) {}
    }
}
