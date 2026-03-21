package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import model.Booking;

public class BookingDAO {

    public void bookRoom(Booking book) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO booking(roomId,customerName,days) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, book.getRoomId());
            ps.setString(2, book.getCustomerName());
            ps.setInt(3, book.getDays());

            ps.executeUpdate();

            System.out.println("Room booked successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
