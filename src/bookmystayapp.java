import java.util.HashMap;
import java.util.Map;


class RoomInventory {

    private HashMap<String, Integer> inventory;


    public RoomInventory() {
        inventory = new HashMap<>();

        inventory.put("Single Room", 5);
        inventory.put("Double Room", 3);
        inventory.put("Suite Room", 2);
    }


    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }


    public void updateAvailability(String roomType, int newCount) {
        inventory.put(roomType, newCount);
    }


    public void displayInventory() {
        System.out.println("----- Current Room Inventory -----");

        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}



public class BookMyStayApp {

    public static void main(String[] args) {

        // UC1
        System.out.println("Welcome to Book My Stay!");
        System.out.println("Application: Hotel Booking Management System");
        System.out.println("Version: 1.0");

        System.out.println("----------------------------------");


        RoomInventory inventory = new RoomInventory();


        inventory.displayInventory();

        System.out.println("----------------------------------");


        System.out.println("Available Single Rooms: "
                + inventory.getAvailability("Single Room"));


        inventory.updateAvailability("Single Room", 4);

        System.out.println("Updated Single Room Availability: "
                + inventory.getAvailability("Single Room"));
    }
}