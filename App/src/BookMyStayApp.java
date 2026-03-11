import java.util.*;

class Room {
    int roomId;
    String type;
    double price;
    boolean isBooked;

    Room(int roomId, String type, double price) {
        this.roomId = roomId;
        this.type = type;
        this.price = price;
        this.isBooked = false;
    }
}

class Hotel {
    String name;
    List<Room> rooms;

    Hotel(String name) {
        this.name = name;
        this.rooms = new ArrayList<>();
    }

    void addRoom(Room room) {
        rooms.add(room);
    }

    void showAvailableRooms() {
        System.out.println("Available rooms in " + name + ":");
        for (Room r : rooms) {
            if (!r.isBooked) {
                System.out.println("Room ID: " + r.roomId +
                        " | Type: " + r.type +
                        " | Price: " + r.price);
            }
        }
    }
}

class Booking {
    int bookingId;
    String customerName;
    Room room;

    Booking(int bookingId, String customerName, Room room) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.room = room;
    }
}

public class BookMyStayApp {

    static List<Hotel> hotels = new ArrayList<>();
    static List<Booking> bookings = new ArrayList<>();
    static int bookingCounter = 1;

    public static void bookRoom(String customerName, int roomId) {
        for (Hotel hotel : hotels) {
            for (Room room : hotel.rooms) {
                if (room.roomId == roomId && !room.isBooked) {
                    room.isBooked = true;

                    Booking booking = new Booking(bookingCounter++, customerName, room);
                    bookings.add(booking);

                    System.out.println("Booking Successful! Booking ID: " + booking.bookingId);
                    return;
                }
            }
        }
        System.out.println("Room not available.");
    }

    public static void cancelBooking(int bookingId) {
        Iterator<Booking> iterator = bookings.iterator();

        while (iterator.hasNext()) {
            Booking b = iterator.next();
            if (b.bookingId == bookingId) {
                b.room.isBooked = false;
                iterator.remove();
                System.out.println("Booking Cancelled.");
                return;
            }
        }

        System.out.println("Booking ID not found.");
    }

    public static void main(String[] args) {

        Hotel h1 = new Hotel("Sea View Hotel");

        h1.addRoom(new Room(101, "Single", 2000));
        h1.addRoom(new Room(102, "Double", 3500));
        h1.addRoom(new Room(103, "Suite", 5000));

        hotels.add(h1);

        h1.showAvailableRooms();

        bookRoom("Rahul", 101);
        bookRoom("Anita", 102);

        cancelBooking(1);

        h1.showAvailableRooms();
    }
}