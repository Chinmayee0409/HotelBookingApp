/**
 * Use Case 9: Error Handling & Validation
 * Book My Stay App
 * Version 9.1
 *
 * @author Chinmayee0409
 */

import java.util.*;


/* Custom Exception */
class InvalidBookingException extends Exception {

    public InvalidBookingException(String message) {
        super(message);
    }
}


/* Reservation Class */
class Reservation {

    private String guestName;
    private String roomType;

    public Reservation(String guestName,
                       String roomType) {

        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }
}


/* Room Inventory */
class RoomInventory {

    private Map<String, Integer> rooms;

    public RoomInventory() {

        rooms = new HashMap<>();

        rooms.put("Single", 2);
        rooms.put("Double", 2);
        rooms.put("Suite", 1);
    }

    public void validateRoom(String roomType)
            throws InvalidBookingException {

        if (!rooms.containsKey(roomType)) {
            throw new InvalidBookingException(
                    "Invalid Room Type : " + roomType);
        }
    }

    public void checkAvailability(String roomType)
            throws InvalidBookingException {

        int available = rooms.get(roomType);

        if (available <= 0) {
            throw new InvalidBookingException(
                    "No Rooms Available for " + roomType);
        }
    }

    public void bookRoom(String roomType) {

        rooms.put(roomType,
                rooms.get(roomType) - 1);
    }

    public void displayInventory() {

        System.out.println("\nCurrent Inventory");

        for (String room : rooms.keySet()) {

            System.out.println(
                    room + " : " + rooms.get(room));
        }
    }
}


/* Booking Service */
class BookingService {

    private RoomInventory inventory;

    public BookingService(RoomInventory inventory) {
        this.inventory = inventory;
    }

    public void book(Reservation reservation) {

        try {

            System.out.println("\nProcessing Booking...");

            inventory.validateRoom(
                    reservation.getRoomType());

            inventory.checkAvailability(
                    reservation.getRoomType());

            inventory.bookRoom(
                    reservation.getRoomType());

            System.out.println(
                    "Booking Confirmed for "
                            + reservation.getGuestName());

        } catch (InvalidBookingException e) {

            System.out.println(
                    "Booking Failed : "
                            + e.getMessage());
        }
    }
}


/* Main Class */
public class UseCase9ErrorHandlingValidation {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("Book My Stay App - Version 9.1");
        System.out.println("Error Handling & Validation");
        System.out.println("=================================");

        RoomInventory inventory =
                new RoomInventory();

        BookingService bookingService =
                new BookingService(inventory);


        // Valid Booking
        bookingService.book(
                new Reservation(
                        "Rahul",
                        "Single"));

        // Valid Booking
        bookingService.book(
                new Reservation(
                        "Priya",
                        "Double"));

        // Invalid Room Type
        bookingService.book(
                new Reservation(
                        "Arjun",
                        "Luxury"));

        // Over Booking
        bookingService.book(
                new Reservation(
                        "Meena",
                        "Suite"));

        bookingService.book(
                new Reservation(
                        "Kiran",
                        "Suite"));


        inventory.displayInventory();
    }
}