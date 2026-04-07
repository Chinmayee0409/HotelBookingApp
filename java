/**
 * Use Case 10: Booking Cancellation & Inventory Rollback
 * Book My Stay App
 * Version 10.1
 *
 * @author Chinmayee0409
 */

import java.util.*;


/* Reservation Class */
class Reservation {

    private String reservationId;
    private String guestName;
    private String roomType;

    public Reservation(String reservationId,
                       String guestName,
                       String roomType) {

        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getReservationId() {
        return reservationId;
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

    private Map<String, Integer> inventory;

    public RoomInventory() {

        inventory = new HashMap<>();

        inventory.put("Single", 2);
        inventory.put("Double", 2);
        inventory.put("Suite", 1);
    }

    public boolean isAvailable(String roomType) {

        return inventory.getOrDefault(roomType, 0) > 0;
    }

    public void allocate(String roomType) {

        inventory.put(roomType,
                inventory.get(roomType) - 1);
    }

    public void release(String roomType) {

        inventory.put(roomType,
                inventory.get(roomType) + 1);
    }

    public void displayInventory() {

        System.out.println("\nCurrent Inventory");

        for (String room : inventory.keySet()) {

            System.out.println(
                    room + " : "
                            + inventory.get(room));
        }
    }
}


/* Booking History */
class BookingHistory {

    private Map<String, Reservation> bookings;

    public BookingHistory() {

        bookings = new HashMap<>();
    }

    public void addBooking(Reservation r) {

        bookings.put(
                r.getReservationId(), r);

        System.out.println(
                "Booking Confirmed : "
                        + r.getReservationId());
    }

    public Reservation getBooking(
            String reservationId) {

        return bookings.get(reservationId);
    }

    public void removeBooking(
            String reservationId) {

        bookings.remove(reservationId);
    }

    public void displayBookings() {

        System.out.println("\nActive Bookings");

        for (Reservation r :
                bookings.values()) {

            System.out.println(
                    r.getReservationId()
                            + " - "
                            + r.getGuestName()
                            + " - "
                            + r.getRoomType());
        }
    }
}


/* Booking Service */
class BookingService {

    private RoomInventory inventory;
    private BookingHistory history;

    public BookingService(
            RoomInventory inventory,
            BookingHistory history) {

        this.inventory = inventory;
        this.history = history;
    }

    public void book(Reservation reservation) {

        System.out.println("\nProcessing Booking...");

        if (!inventory.isAvailable(
                reservation.getRoomType())) {

            System.out.println(
                    "Booking Failed : No Rooms Available");

            return;
        }

        inventory.allocate(
                reservation.getRoomType());

        history.addBooking(reservation);
    }
}


/* Cancellation Service */
class CancellationService {

    private RoomInventory inventory;
    private BookingHistory history;
    private Stack<String> rollbackStack;

    public CancellationService(
            RoomInventory inventory,
            BookingHistory history) {

        this.inventory = inventory;
        this.history = history;
        rollbackStack = new Stack<>();
    }

    public void cancel(String reservationId) {

        System.out.println("\nProcessing Cancellation...");

        Reservation reservation =
                history.getBooking(reservationId);

        if (reservation == null) {

            System.out.println(
                    "Cancellation Failed : Reservation Not Found");

            return;
        }

        rollbackStack.push(
                reservation.getReservationId());

        inventory.release(
                reservation.getRoomType());

        history.removeBooking(
                reservation.getReservationId());

        System.out.println(
                "Booking Cancelled : "
                        + reservationId);
    }

    public void showRollbackStack() {

        System.out.println(
                "\nRollback Stack : "
                        + rollbackStack);
    }
}


/* Main Class */
public class UseCase10BookingCancellation {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("Book My Stay App - Version 10.1");
        System.out.println("Booking Cancellation & Rollback");
        System.out.println("=================================");


        RoomInventory inventory =
                new RoomInventory();

        BookingHistory history =
                new BookingHistory();

        BookingService bookingService =
                new BookingService(
                        inventory, history);

        CancellationService cancelService =
                new CancellationService(
                        inventory, history);


        // Bookings
        bookingService.book(
                new Reservation(
                        "RES101",
                        "Rahul",
                        "Single"));

        bookingService.book(
                new Reservation(
                        "RES102",
                        "Priya",
                        "Double"));

        bookingService.book(
                new Reservation(
                        "RES103",
                        "Arjun",
                        "Suite"));


        history.displayBookings();
        inventory.displayInventory();


        // Cancellation
        cancelService.cancel("RES102");

        cancelService.cancel("RES999"); // invalid


        history.displayBookings();
        inventory.displayInventory();

        cancelService.showRollbackStack();
    }
}