package main;

import java.util.Scanner;

import model.Booking;
import model.Room;
import service.RoomService;
import service.BookingService;

public class HotelApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        RoomService roomService = new RoomService();
        BookingService bookingService = new BookingService();

        while(true) {

            System.out.println("1 Add Room");
            System.out.println("2 Book Room");
            System.out.println("3 Available rooms:");
            System.out.println("4 Exit");

            int choice = sc.nextInt();

            if(choice == 1) {

                System.out.println("Room ID:");
                int id = sc.nextInt();
                sc.nextLine();
                
                System.out.println("Type:");
                String type = sc.nextLine();

                System.out.println("Price:");
                double price = sc.nextDouble();

                roomService.createRoom(new Room(id,type,price));

            }

            else if(choice == 2) {

                System.out.println("Room ID:");
                int roomId = sc.nextInt();

                System.out.println("Customer Name:");
                String name = sc.next();

                System.out.println("Days:");
                int days = sc.nextInt();

                bookingService.book(new Booking(roomId,name,days));

            }

            else if(choice==3){
                roomService.showRooms();
            }else {
            	break;
            }
        }

    }
}