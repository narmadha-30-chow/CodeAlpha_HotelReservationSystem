import java.util.ArrayList;
import java.util.Scanner;

class Room {
    int number;
    String type;
    double price;
    boolean available;

    Room(int number, String type, double price) {
        this.number = number;
        this.type = type;
        this.price = price;
        this.available = true;
    }
}

class Reservation {
    String guestName;
    Room room;

    Reservation(String guestName, Room room) {
        this.guestName = guestName;
        this.room = room;
    }
}

public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Reservation> reservations = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Available rooms
        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));
        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));
        rooms.add(new Room(301, "Suite", 4000));

        while (true) {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Booking Details");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    showRooms();
                    break;

                case 2:
                    bookRoom(sc);
                    break;

                case 3:
                    cancelReservation(sc);
                    break;

                case 4:
                    showBookings();
                    break;

                case 5:
                    System.out.println("Thank you for using Hotel Reservation System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void showRooms() {

        System.out.println("\n===== AVAILABLE ROOMS =====");

        for (Room room : rooms) {

            if (room.available) {
                System.out.println(
                    "Room " + room.number +
                    " | " + room.type +
                    " | ₹" + room.price
                );
            }
        }
    }

    static void bookRoom(Scanner sc) {

        showRooms();

        System.out.print("\nEnter room number: ");
        int roomNumber = sc.nextInt();

        Room selectedRoom = null;

        for (Room room : rooms) {

            if (room.number == roomNumber && room.available) {
                selectedRoom = room;
                break;
            }
        }

        if (selectedRoom == null) {
            System.out.println("Room not available!");
            return;
        }

        sc.nextLine();

        System.out.print("Enter guest name: ");
        String guestName = sc.nextLine();

        System.out.println("\n===== PAYMENT =====");
        System.out.println("Amount: ₹" + selectedRoom.price);
        System.out.println("Payment successful!");

        selectedRoom.available = false;

        Reservation reservation =
                new Reservation(guestName, selectedRoom);

        reservations.add(reservation);

        System.out.println("\nBooking successful!");
        System.out.println("Guest: " + guestName);
        System.out.println("Room: " + selectedRoom.number);
        System.out.println("Type: " + selectedRoom.type);
    }

    static void cancelReservation(Scanner sc) {

        System.out.print("Enter room number to cancel: ");
        int roomNumber = sc.nextInt();

        Reservation found = null;

        for (Reservation reservation : reservations) {

            if (reservation.room.number == roomNumber) {
                found = reservation;
                break;
            }
        }

        if (found != null) {

            found.room.available = true;
            reservations.remove(found);

            System.out.println("Reservation cancelled successfully!");

        } else {

            System.out.println("Reservation not found!");
        }
    }

    static void showBookings() {

        System.out.println("\n===== BOOKING DETAILS =====");

        if (reservations.isEmpty()) {
            System.out.println("No bookings available.");
            return;
        }

        for (Reservation reservation : reservations) {

            System.out.println(
                "Guest Name: " + reservation.guestName
            );

            System.out.println(
                "Room Number: " + reservation.room.number
            );

            System.out.println(
                "Room Type: " + reservation.room.type
            );

            System.out.println(
                "Price: ₹" + reservation.room.price
            );

            System.out.println("---------------------------");
        }
    }
}