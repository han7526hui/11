import java.time.LocalDateTime;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.LinkedList;

public class BikeService {
    private final Queue<BikeRequest> bikeRequest = new ArrayDeque<>();
     public static LinkedList<Bike> bikes = new LinkedList<>();

    static {
        bikes.add(new Bike("B001", true, 85, LocalDateTime.now(), "Campus A"));
        bikes.add(new Bike("B002", false, 40, LocalDateTime.now(), "Campus B"));
        bikes.add(new Bike("B003", true, 92, LocalDateTime.now(), "Campus A"));
    }

    public String validateLocation(String location) {
        for (Bike bike : BikeService.bikes) {
            if (location.equals(bike.getLocation()) && bike.isAvailable()) {
                System.out.println("A bike is available at the location you requested.");
                return bike.getBikeID();
            }
        }
        
        System.out.println("Sorry, no bikes are available at the location you requested. Please try again later.");
        return null;
    }

    public void reserveBike(String bikeID, String emailAddress, LocalDateTime tripStartTime, LinkedList<ActiveRental> activeRentalsList) {
        if (bikeID != null) {
            for (Bike bike : BikeService.bikes) {
                if (bike.getBikeID().equals(bikeID)) {
                    bike.setAvailable(false);
                    bike.setLastUsedTime(tripStartTime);
                    System.out.println("Reserving the bike with the " + bikeID + ". Please following the on-screen instructions to locate the bike and start your pleasant journey.");
                    ActiveRental activeRental = new ActiveRental(bikeID, emailAddress, tripStartTime);
                    activeRentalsList.add(activeRental);
                    break;
                }
            }
        } else {
            System.out.println("Adding your request to the waiting queue...");
            BikeRequest request = new BikeRequest(emailAddress, validateLocation(null), tripStartTime); 
            bikeRequest.offer(request); 
            System.out.println("Your reservation request has been added to the queue. You will be notified when a bike is available.");
        }
    }

public void removeTrip(String bikeID) {
    
        releaseBike(bikeID);
        
        if (!bikeRequest.isEmpty()) {
            BikeRequest nextRequest = bikeRequest.poll();
            System.out.println("\n=== Assigning bike to next user in queue ===");
            System.out.println("Bike " + bikeID + " assigned to: " + nextRequest.getUserEmail());
            System.out.println("Request time: " + nextRequest.getRequestTime());

        } else {
            System.out.println("\nNo pending reservation requests in the queue.");
        }
    }

    public void releaseBike(String bikeID) {
        for (Bike bike : BikeService.bikes) {
            if (bike.getBikeID().equals(bikeID)) {
                bike.setAvailable(true);
                bike.setLastUsedTime(LocalDateTime.now());
                System.out.println("Your trip has ended. Thank you for riding with us.");
                break;
            }
        }
    }

    public boolean isLocationValid(String location) {
        return "Campus A".equals(location) || "Campus B".equals(location) || "Campus C".equals(location);
    }

    public void viewPendingRequests() {
        System.out.println("\n=== Pending Bike Requests ===");
        for (BikeRequest req : bikeRequest) {
            System.out.println(req); 
        }
        System.out.println("============================");
    }

    public Queue<BikeRequest> getBikeRequestQueue() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getBikeRequestQueue'");
    }

    public void viewSystemLogs() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'viewSystemLogs'");
    }

}
