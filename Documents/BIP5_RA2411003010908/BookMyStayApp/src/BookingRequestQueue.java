import java.util.LinkedList;
import java.util.Queue;

public class BookingRequestQueue {

    private Queue<Reservation> requestQueue;

    public BookingRequestQueue() {
        requestQueue = new LinkedList<>();
    }

    public void addBookingRequest(Reservation reservation) {
        requestQueue.add(reservation);
        System.out.println("Booking request added: "
                + reservation.getGuestName() + " -> "
                + reservation.getRoomType());
    }

    public Reservation processNextRequest() {
        return requestQueue.poll();
    }

    public boolean isEmpty() {
        return requestQueue.isEmpty();
    }
}