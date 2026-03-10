import java.util.*;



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




class BookingRequestQueue {

    private Queue<Reservation> queue = new LinkedList<>();

    public void addRequest(Reservation r) {
        queue.add(r);
        System.out.println("Request added: " + r.getGuestName() + " -> " + r.getRoomType());
    }

    public Reservation getNextRequest() {
        return queue.poll(); // FIFO
    }

    public boolean hasRequests() {
        return !queue.isEmpty();
    }
}




class RoomInventory {

    private HashMap<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {

        inventory.put("Single", 2);
        inventory.put("Double", 2);
        inventory.put("Suite", 1);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public void decrementRoom(String roomType) {

        int current = inventory.get(roomType);
        inventory.put(roomType, current - 1);
    }
}




class BookingService {


    private Set<String> allocatedRoomIds = new HashSet<>();


    private HashMap<String, Set<String>> allocatedRooms = new HashMap<>();

    public void processBookings(BookingRequestQueue queue, RoomInventory inventory) {

        while (queue.hasRequests()) {

            Reservation request = queue.getNextRequest();
            String roomType = request.getRoomType();

            System.out.println("\nProcessing request for " + request.getGuestName());

            int available = inventory.getAvailability(roomType);

            if (available > 0) {


                String roomId = generateRoomId(roomType);


                while (allocatedRoomIds.contains(roomId)) {
                    roomId = generateRoomId(roomType);
                }

                allocatedRoomIds.add(roomId);


                allocatedRooms
                        .computeIfAbsent(roomType, k -> new HashSet<>())
                        .add(roomId);


                inventory.decrementRoom(roomType);

                System.out.println("Booking Confirmed!");
                System.out.println("Guest: " + request.getGuestName());
                System.out.println("Room Type: " + roomType);
                System.out.println("Assigned Room ID: " + roomId);

            } else {

                System.out.println("Booking Failed - No rooms available for " + roomType);
            }
        }
    }

    private String generateRoomId(String roomType) {

        int number = (int)(Math.random() * 100);
        return roomType.substring(0,1).toUpperCase() + number;
    }
}




public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("Welcome to Book My Stay");
        System.out.println("Hotel Booking Management System v1.0");
        System.out.println("--------------------------------");

        BookingRequestQueue queue = new BookingRequestQueue();

        // Guests submit booking requests
        queue.addRequest(new Reservation("Abhi", "Single"));
        queue.addRequest(new Reservation("subha", "Double"));
        queue.addRequest(new Reservation("Vanmathi", "Single"));


        RoomInventory inventory = new RoomInventory();

        BookingService bookingService = new BookingService();


        bookingService.processBookings(queue, inventory);

        System.out.println("\nAll requests processed.");
    }
}