package service;

import dao.RoomDAO;
import model.Room;

public class RoomService {

    RoomDAO dao = new RoomDAO();

    public void createRoom(Room room) {
        dao.addRoom(room);
    }
    public void showRooms() {
    	dao.getAllRooms();
    }
}