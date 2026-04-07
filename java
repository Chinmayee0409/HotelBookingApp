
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

    public void display() {

        System.out.println("Reservation ID : " + reservationId);
        System.out.println("Guest Name     : " + guestName);
        System.out.println("Room Type      : " + roomType);
        System.out.println("-----------------------------");
    }
}


/* Booking History Class */
class BookingHistory {

    private List<Reservation> history;

    public BookingHistory() {
        history = new ArrayList<>();
    }

    // Add booking
    public void addReservation(Reservation reservation) {

        history.add(reservation);

        System.out.println("Booking Stored : "
                + reservation.getReservationId());
    }

    // Get History
    public List<Reservation> getHistory() {
        return history;
    }

    // Display History
    public void displayHistory() {

        System.out.println("\n===== Booking History =====");

        for (Reservation r : history) {
            r.display();
        }
    }
}


/* Booking Report Service */
class BookingReportService {

    private BookingHistory history;

    public BookingReportService(BookingHistory history) {
        this.history = history;
    }

    // Generate Summary Report
    public void generateSummary() {

        System.out.println("\n===== Booking Summary Report =====");

        Map<String, Integer> roomCount =
                new HashMap<>();

        for (Reservation r :
                history.getHistory()) {

            roomCount.put(
                    r.getRoomType(),
                    roomCount.getOrDefault(
                            r.getRoomType(), 0) + 1);
        }

        for (String room :
                roomCount.keySet()) {

            System.out.println(
                    room + " Bookings : "
                            + roomCount.get(room));
        }

        System.out.println("Total Bookings : "
                + history.getHistory().size());
    }
}


/* Main Class */
public class UseCase8BookingHistoryReport {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("Book My Stay App - Version 8.1");
        System.out.println("Booking History & Reporting");
        System.out.println("=================================");

        BookingHistory history =
                new BookingHistory();

        // Confirmed Reservations
        history.addReservation(
                new Reservation(
                        "RES-201",
                        "Rahul",
                        "Single Room"));

        history.addReservation(
                new Reservation(
                        "RES-202",
                        "Priya",
                        "Double Room"));

        history.addReservation(
                new Reservation(
                        "RES-203",
                        "Arjun",
                        "Single Room"));

        history.addReservation(
                new Reservation(
                        "RES-204",
                        "Meena",
                        "Suite Room"));


        // Display History
        history.displayHistory();


        // Generate Report
        BookingReportService report =
                new BookingReportService(history);

        report.generateSummary();
    }
}