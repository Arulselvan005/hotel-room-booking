package service;

import dao.BookingDAO;
import model.Booking;

public class BookingService {

    BookingDAO dao = new BookingDAO();

    public void book(Booking book) {
        dao.bookRoom(book);
    }
}