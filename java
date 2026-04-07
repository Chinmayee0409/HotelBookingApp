/**
 * Use Case 12: Data Persistence & System Recovery
 * Book My Stay App
 * Version 12.1
 *
 * @author Chinmayee0409
 */

import java.io.*;
import java.util.*;


/* Reservation Class */
class Reservation implements Serializable {

    private static final long serialVersionUID = 1L;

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

    public String toString() {

        return reservationId + " - "
                + guestName + " - "
                + roomType;
    }
}


/* System State Class */
class SystemState implements Serializable {

    private static final long serialVersionUID = 1L;

    Map<String, Integer> inventory;
    Map<String, Reservation> bookings;

    public SystemState(
            Map<String, Integer> inventory,
            Map<String, Reservation> bookings) {

        this.inventory = inventory;
        this.bookings = bookings;
    }
}


/* Persistence Service */
class PersistenceService {

    private static final String FILE_NAME =
            "booking_state.ser";

    public static void save(SystemState state) {

        try (ObjectOutputStream out =
                     new ObjectOutputStream(
                             new FileOutputStream(FILE_NAME))) {

            out.writeObject(state);

            System.out.println(
                    "System State Saved Successfully");

        } catch (Exception e) {

            System.out.println(
                    "Error Saving State : "
                            + e.getMessage());
        }
    }


    public static SystemState load() {

        try (ObjectInputStream in =
                     new ObjectInputStream(
                             new FileInputStream(FILE_NAME))) {

            System.out.println(
                    "System State Restored Successfully");

            return (SystemState) in.readObject();

        } catch (Exception e) {

            System.out.println(
                    "No Previous Data Found. Starting Fresh");

            return null;
        }
    }
}


/* Booking System */
class BookingSystem {

    Map<String, Integer> inventory;
    Map<String, Reservation> bookings;

    public BookingSystem() {

        SystemState state =
                PersistenceService.load();

        if (state != null) {

            inventory = state.inventory;
            bookings = state.bookings;

        } else {

            inventory = new HashMap<>();
            bookings = new HashMap<>();

            inventory.put("Single", 2);
            inventory.put("Double", 2);
            inventory.put("Suite", 1);
        }
    }


    public void book(Reservation r) {

        if (inventory.getOrDefault(
                r.getRoomType(), 0) <= 0) {

            System.out.println(
                    "No Rooms Available");
            return;
        }

        inventory.put(
                r.getRoomType(),
                inventory.get(r.getRoomType()) - 1);

        bookings.put(
                r.getReservationId(), r);

        System.out.println(
                "Booking Confirmed : "
                        + r.getReservationId());
    }


    public void display() {

        System.out.println("\nBookings");

        for (Reservation r :
                bookings.values()) {

            System.out.println(r);
        }

        System.out.println("\nInventory");

        for (String room :
                inventory.keySet()) {

            System.out.println(
                    room + " : "
                            + inventory.get(room));
        }
    }


    public void save() {

        SystemState state =
                new SystemState(
                        inventory, bookings);

        PersistenceService.save(state);
    }
}


/* Main Class */
public class UseCase12DataPersistenceRecovery {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("Book My Stay App - Version 12.1");
        System.out.println("Data Persistence & Recovery");
        System.out.println("=================================");


        BookingSystem system =
                new BookingSystem();


        system.book(
                new Reservation(
                        "RES201",
                        "Rahul",
                        "Single"));

        system.book(
                new Reservation(
                        "RES202",
                        "Priya",
                        "Double"));


        system.display();


        // Save Before Exit
        system.save();
    }
}