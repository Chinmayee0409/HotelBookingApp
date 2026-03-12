public class UseCase10BookingCancellation {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();

        CancellationService cancellationService = new CancellationService();

        cancellationService.registerBooking("RES101", "Single");
        cancellationService.registerBooking("RES102", "Double");
        cancellationService.registerBooking("RES103", "Suite");

        System.out.println("\nCancelling bookings...");

        cancellationService.cancelBooking("RES103", inventory);
        cancellationService.cancelBooking("RES102", inventory);

        System.out.println();

        cancellationService.showRollbackHistory();

        System.out.println("\nUpdated Inventory:");
        System.out.println(inventory.getRoomAvailability());
    }
}