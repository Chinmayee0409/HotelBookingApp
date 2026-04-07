

import java.util.*;

// Reservation Class
class Reservation {

    private String guestName;
    private String roomType;

    public Reservation(String guestName, String roomType) {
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


// Room Inventory Class
class RoomInventory {

    private Map<String, Integer> inventory;

    public RoomInventory() {

        inventory = new HashMap<>();

        inventory.put("Single Room", 3);
        inventory.put("Double Room", 2);
        inventory.put("Suite Room", 1);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public void updateAvailability(String roomType, int count) {
        inventory.put(roomType, count);
    }

    public void displayInventory() {

        System.out.println("\n===== Updated Inventory =====");

        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}


// Booking Request Queue
class BookingRequestQueue {

    private Queue<Reservation> bookingQueue;

    public BookingRequestQueue() {
        bookingQueue = new LinkedList<>();
    }

    public void addRequest(Reservation reservation) {

        bookingQueue.add(reservation);

        System.out.println("Booking request added for "
                + reservation.getGuestName());
    }

    public Reservation pollRequest() {
        return bookingQueue.poll();
    }

    public boolean isEmpty() {
        return bookingQueue.isEmpty();
    }
}


// Room Allocation Service
class RoomAllocationService {

    private RoomInventory inventory;
    private BookingRequestQueue queue;

    private Set<String> allocatedRooms;
    private Map<String, Set<String>> allocationMap;

    private int roomCounter = 1;

    public RoomAllocationService(RoomInventory inventory,
                                 BookingRequestQueue queue) {

        this.inventory = inventory;
        this.queue = queue;

        allocatedRooms = new HashSet<>();
        allocationMap = new HashMap<>();
    }

    public void processBookings() {

        System.out.println("\n===== Processing Bookings =====");

        while (!queue.isEmpty()) {

            Reservation reservation = queue.pollRequest();

            allocateRoom(reservation);
        }
    }

    private void allocateRoom(Reservation reservation) {

        String roomType = reservation.getRoomType();

        int available = inventory.getAvailability(roomType);

        if (available > 0) {

            String roomId = generateRoomId(roomType);

            allocatedRooms.add(roomId);

            allocationMap
                    .computeIfAbsent(roomType, k -> new HashSet<>())
                    .add(roomId);

            inventory.updateAvailability(roomType, available - 1);

            System.out.println("\nReservation Confirmed");
            System.out.println("Guest : " + reservation.getGuestName());
            System.out.println("Room Type : " + roomType);
            System.out.println("Room ID : " + roomId);

        } else {

            System.out.println("\nNo Room Available");
            System.out.println("Guest : " + reservation.getGuestName());
            System.out.println("Requested : " + roomType);
        }
    }

    private String generateRoomId(String roomType) {

        String prefix = roomType
                .replace(" ", "")
                .substring(0, 2)
                .toUpperCase();

        return prefix + "-" + (roomCounter++);
    }

    public void displayAllocations() {

        System.out.println("\n===== Room Allocations =====");

        for (String roomType : allocationMap.keySet()) {

            System.out.println(roomType + " -> "
                    + allocationMap.get(roomType));
        }
    }
}


// Main Class
public class UseCase6RoomAllocationService {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("Book My Stay App - Version 6.1");
        System.out.println("Reservation Confirmation System");
        System.out.println("====================================");

        RoomInventory inventory = new RoomInventory();

        BookingRequestQueue queue = new BookingRequestQueue();

        queue.addRequest(new Reservation("Rahul", "Single Room"));
        queue.addRequest(new Reservation("Priya", "Double Room"));
        queue.addRequest(new Reservation("Arjun", "Suite Room"));
        queue.addRequest(new Reservation("Kiran", "Single Room"));
        queue.addRequest(new Reservation("Meena", "Single Room"));

        RoomAllocationService allocation =
                new RoomAllocationService(inventory, queue);

        allocation.processBookings();

        allocation.displayAllocations();

        inventory.displayInventory();
    }
}