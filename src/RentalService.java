import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.Iterator;

public class RentalService {

    public static final double BASE_FARE = 3.0;
    private LinkedList<ActiveRental> activeRentalsList = new LinkedList<>();

    public void simulateApplicationInput(RegisteredUsers user) {
        
        System.out.println("\n=== Simulating Application Input ===");
        user.displayUserType(); 
        double finalPrice = user.calculateFare(BASE_FARE);
        System.out.println("Base Fare: " + BASE_FARE);
        System.out.println("Final Price after discount: " + finalPrice);
        System.out.println("====================================\n");
    }

    public void removeTrip(String bikeID, RegisteredUsers user, BikeService bikeService) {
    
        endRental(bikeID, bikeService);
        double totalFare = user.calculateFare(BASE_FARE);
        
        System.out.println("\n=== Trip Fare Calculation ===");
        user.displayUserType(); 
        System.out.println("Base Fare: $" + BASE_FARE);
        System.out.println("Total Fare Due: $" + totalFare);
        System.out.println("============================\n");
    }

    public void startRental(String bikeID, String emailAddress, BikeService bikeService) {
        LocalDateTime tripStartTime = LocalDateTime.now();
        bikeService.reserveBike(bikeID, emailAddress, tripStartTime, activeRentalsList);
    }

    public void endRental(String bikeID, BikeService bikeService) {
        Iterator<ActiveRental> iterator = activeRentalsList.iterator();
        while (iterator.hasNext()) {
            ActiveRental rental = iterator.next();
            if (rental.getBikeID().equals(bikeID)) {
                iterator.remove();
                break;
            }
        }
        bikeService.releaseBike(bikeID);
    }

    public void cancelRental(String bikeID, BikeService bikeService) {
        endRental(bikeID, bikeService);
        System.out.println("Rental for bike " + bikeID + " has been cancelled.");
    }

    public void trackActiveRentals() {
        if (activeRentalsList.isEmpty()) {
            System.out.println("No active rentals at the moment.");
        } else {
            for (ActiveRental rental : activeRentalsList) {
                System.out.println(rental);
            }
        }
    }

    public LinkedList<ActiveRental> getActiveRentalsList() {
        return activeRentalsList;
    }
}