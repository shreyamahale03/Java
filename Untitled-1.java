import java.util.*;

// 🔹 Custom Exceptions
class RoomNotAvailableException extends Exception {
    RoomNotAvailableException(String msg) {
        super(msg);
    }
}

class InvalidBookingException extends Exception {
    InvalidBookingException(String msg) {
        super(msg);
    }
}

// 🔹 Base Class
class Room {
    int roomId;
    String roomType;
    double price;
    boolean isAvailable;

    // Constructor chaining
    Room() {
        this(0, "Unknown", 0.0, true);
    }

    Room(int roomId, String roomType, double price, boolean isAvailable) {
        this.roomId = roomId;
        this.roomType = roomType;
        this.price = price;
        this.isAvailable = isAvailable;
    }

    // Method to book room (will be overridden)
    void bookRoom() throws RoomNotAvailableException {
        if (!isAvailable) {
            throw new RoomNotAvailableException("Room not available!");
        }
        isAvailable = false;
    }

    void display() {
        System.out.println(roomId + " " + roomType + " " + price + " Available: " + isAvailable);
    }
}

// 🔹 Luxury Room
class LuxuryRoom extends Room {
    String amenities;

    LuxuryRoom(int roomId, double price, boolean isAvailable, String amenities) {
        super(roomId, "Luxury", price, isAvailable); // constructor chaining
        this.amenities = amenities;
    }

    // Polymorphism (override)
    @Override
    void bookRoom() throws RoomNotAvailableException {
        super.bookRoom();
        System.out.println("Luxury Room booked with amenities: " + amenities);
    }
}

// 🔹 Economy Room
class EconomyRoom extends Room {
    String facility;

    EconomyRoom(int roomId, double price, boolean isAvailable, String facility) {
        super(roomId, "Economy", price, isAvailable);
        this.facility = facility;
    }

    @Override
    void bookRoom() throws RoomNotAvailableException {
        super.bookRoom();
        System.out.println("Economy Room booked with facility: " + facility);
    }
}

// 🔹 Customer Class
class Customer {
    int customerId;
    String name;
    String email;

    Customer(int customerId, String name, String email) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
    }

    // Book Room
    void bookRoom(Room room, Map<Customer, Room> bookings)
            throws RoomNotAvailableException, InvalidBookingException {

        if (bookings.containsKey(this)) {
            throw new InvalidBookingException("Customer already has a booking!");
        }

        room.bookRoom(); // polymorphism
        bookings.put(this, room);

        System.out.println(name + " booked Room ID: " + room.roomId);
    }

    // Cancel Booking
    void cancelBooking(Map<Customer, Room> bookings) throws InvalidBookingException {
        if (!bookings.containsKey(this)) {
            throw new InvalidBookingException("No booking found!");
        }

        Room room = bookings.get(this);
        room.isAvailable = true;
        bookings.remove(this);

        System.out.println(name + " canceled booking for Room ID: " + room.roomId);
    }
}

// 🔹 Main Class
public class Main {
    public static void main(String[] args) {

        List<Room> rooms = new ArrayList<>();
        Map<Customer, Room> bookings = new HashMap<>();

        // Add rooms
        rooms.add(new LuxuryRoom(101, 5000, true, "Pool, Spa"));
        rooms.add(new EconomyRoom(102, 2000, true, "WiFi"));

        // Create customers
        Customer c1 = new Customer(1, "Shreya", "shreya@gmail.com");

        try {
            // Book first available room
            for (Room r : rooms) {
                if (r.isAvailable) {
                    c1.bookRoom(r, bookings);
                    break;
                }
            }

            // Cancel booking
            c1.cancelBooking(bookings);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}