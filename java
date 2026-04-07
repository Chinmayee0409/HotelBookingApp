public class UseCase5BookingRequestQueue {

    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("Book My Stay App - Version 5.1");
        System.out.println("Booking Request Queue (FIFO)");
        System.out.println("===================================");

        // Create Booking Queue
        BookingRequestQueue queue = new BookingRequestQueue();

        // Create Reservations
        Reservation r1 = new Reservation("Rahul", "Single Room");
        Reservation r2 = new Reservation("Priya", "Double Room");
        Reservation r3 = new Reservation("Arjun", "Suite Room");

        // Add Requests
        queue.addRequest(r1);
        queue.addRequest(r2);
        queue.addRequest(r3);

        // Display Queue
        queue.displayRequests();

        // Show Next Request
        System.out.println("\nNext Request to Process:");
        queue.getNextRequest().displayReservation();
    }
}