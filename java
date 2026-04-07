public class java {

    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("   Book My Stay App - Version 3.1");
        System.out.println("   Centralized Room Inventory");
        System.out.println("===================================");

        // Create inventory object
        RoomInventory inventory = new RoomInventory();

        // Display Inventory
        inventory.displayInventory();

        // Get availability
        System.out.println("\nChecking Availability:");
        System.out.println("Single Room Available: " +
                inventory.getAvailability("Single Room"));

        // Update availability
        System.out.println("\nUpdating Inventory...");
        inventory.updateAvailability("Single Room", 8);

        // Display Updated Inventory
        inventory.displayInventory();
    }
}