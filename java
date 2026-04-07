/**
 * Use Case 11: Concurrent Booking Simulation
 * Book My Stay App
 * Version 11.1
 *
 * @author Chinmayee0409
 */

import java.util.*;


/* Reservation Request */
class BookingRequest {

    private String guestName;
    private String roomType;

    public BookingRequest(String guestName,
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


/* Shared Inventory */
class RoomInventory {

    private Map<String, Integer> inventory;

    public RoomInventory() {

        inventory = new HashMap<>();

        inventory.put("Single", 2);
        inventory.put("Double", 2);
        inventory.put("Suite", 1);
    }

    // Critical Section
    public synchronized boolean allocateRoom(
            String guest,
            String roomType) {

        int available =
                inventory.getOrDefault(roomType, 0);

        if (available > 0) {

            System.out.println(
                    Thread.currentThread().getName()
                            + " Booking for "
                            + guest
                            + " -> "
                            + roomType);

            inventory.put(
                    roomType,
                    available - 1);

            System.out.println(
                    "Confirmed : "
                            + guest);

            return true;
        }

        System.out.println(
                "Failed : "
                        + guest
                        + " (No "
                        + roomType
                        + " Available)");

        return false;
    }


    public void displayInventory() {

        System.out.println("\nFinal Inventory");

        for (String room :
                inventory.keySet()) {

            System.out.println(
                    room + " : "
                            + inventory.get(room));
        }
    }
}


/* Booking Processor Thread */
class BookingProcessor extends Thread {

    private Queue<BookingRequest> queue;
    private RoomInventory inventory;

    public BookingProcessor(
            Queue<BookingRequest> queue,
            RoomInventory inventory,
            String name) {

        super(name);
        this.queue = queue;
        this.inventory = inventory;
    }


    public void run() {

        while (true) {

            BookingRequest request;

            synchronized (queue) {

                if (queue.isEmpty())
                    break;

                request = queue.poll();
            }

            inventory.allocateRoom(
                    request.getGuestName(),
                    request.getRoomType());

            try {
                Thread.sleep(100);
            } catch (Exception e) {
            }
        }
    }
}


/* Main Class */
public class UseCase11ConcurrentBookingSimulation {

    public static void main(String[] args)
            throws InterruptedException {

        System.out.println("=================================");
        System.out.println("Book My Stay App - Version 11.1");
        System.out.println("Concurrent Booking Simulation");
        System.out.println("=================================");


        Queue<BookingRequest> queue =
                new LinkedList<>();

        RoomInventory inventory =
                new RoomInventory();


        // Multiple Guest Requests
        queue.add(
                new BookingRequest(
                        "Rahul",
                        "Single"));

        queue.add(
                new BookingRequest(
                        "Priya",
                        "Single"));

        queue.add(
                new BookingRequest(
                        "Arjun",
                        "Single"));

        queue.add(
                new BookingRequest(
                        "Meena",
                        "Double"));

        queue.add(
                new BookingRequest(
                        "Kiran",
                        "Suite"));

        queue.add(
                new BookingRequest(
                        "Anu",
                        "Suite"));


        // Multiple Threads
        Thread t1 =
                new BookingProcessor(
                        queue, inventory,
                        "Thread-1");

        Thread t2 =
                new BookingProcessor(
                        queue, inventory,
                        "Thread-2");

        Thread t3 =
                new BookingProcessor(
                        queue, inventory,
                        "Thread-3");


        t1.start();
        t2.start();
        t3.start();


        t1.join();
        t2.join();
        t3.join();


        inventory.displayInventory();
    }
}