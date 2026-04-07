public class java {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("Book My Stay App - Version 4.1");
        System.out.println("Room Search & Availability");
        System.out.println("=================================");

        // Create Inventory
        RoomInventory inventory = new RoomInventory();

        // Create Room List
        List<Room> rooms = new ArrayList<>();

        rooms.add(new SingleRoom());
        rooms.add(new DoubleRoom());
        rooms.add(new SuiteRoom());

        // Create Search Service
        RoomSearchService search = new RoomSearchService(inventory);

        // Search Available Rooms
        search.searchAvailableRooms(rooms);
    }
}
Compile Prog