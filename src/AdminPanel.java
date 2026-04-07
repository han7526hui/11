import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AdminPanel {
    private Scanner scanner;
    private UserService userService; 
    private static BikeService bikeService;
    private RentalService rentalService;

    public AdminPanel(BikeService bikeService) {
        this.scanner = new Scanner(System.in);
        this.userService = new UserService();
        this.rentalService = new RentalService(); 
        AdminPanel.bikeService = bikeService;
    }

    private void displayMenu() {
        System.out.println("\n=== Admin Panel ===");
        System.out.println("1. Demo the Bike Rental System");
        System.out.println("2. Manage Users (Add/Remove/Update)");
        System.out.println("3. View System Logs"); 
        System.out.println("4. Manage Pending Bike Requests");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    private void viewSystemLogs() {
        System.out.println("\n=== System Logs ===");
        bikeService.viewSystemLogs();
        System.out.println("==================");
    }
    void takeUserInput() {
        int choice;
        do {
            displayMenu();
            choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    RegisteredUsers newUser = userService.addNewUsers(
                            "Test User", "test@example.com", "1999-01-01","6222123456788765", "12/28", "100", "123", "VIP"
                    );
                    rentalService.simulateApplicationInput(newUser);
                    break;
                case 2:
                    userManagementOptions();
                    break;
                case 3:
        
                    viewSystemLogs();
                    break;
                case 4:
                    managePendingRequests();
                    break;
                case 5:
                    System.out.println("Exiting Admin Panel...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);
        scanner.close();
    }

    private void managePendingRequests() {
        int choice;
        do {
            System.out.println("\n=== Manage Pending Bike Requests ===");
            System.out.println("1. View Queue");
            System.out.println("2. Update Queue");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                
                    System.out.println("\n=== Pending Bike Requests ===");
                    bikeService.viewPendingRequests();
                    System.out.println("============================");
                    break;
                case 2:
                    updateQueue();
                    break;
                case 3:
                    System.out.println("Exiting Manage Pending Bike Requests...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 3);
    }

    private void updateQueue() {
        throw new UnsupportedOperationException("Unimplemented method 'updateQueue'");
    }

    private void userManagementOptions() {
        System.out.println("\n=== User Management ===");
        System.out.println("1. Add User");
        System.out.println("2. Remove User");
        System.out.println("3. Update User");
        System.out.print("Enter your choice: ");
        
        int userChoice = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter user email: ");
        String email = scanner.nextLine();

       
        switch (userChoice) {
            case 1:
                userService.addUser(email); 
                break;
            case 2:
                userService.removeUser(email); 
                break;
            case 3:
                userService.updateUser(email); 
                break;
            default:
                System.out.println("Invalid user management choice.");
        }
    }

    class UserService {
    private List<RegisteredUsers> registeredUsersList = new ArrayList<>();

    public RegisteredUsers addNewUsers(String fullName, String emailAddress, String dateOfBirth,
                                       String cardNumber, String cardExpiryDate, String feeToCharge,
                                       String cvv, String userType) {
        RegisteredUsers newUser;
        if (userType.equalsIgnoreCase("VIP")) {
            newUser = new VIPUser(fullName, emailAddress, dateOfBirth,
                                  cardNumber, cardExpiryDate, feeToCharge,
                                  cvv, userType);
        } else {
            newUser = new RegularUser(fullName, emailAddress, dateOfBirth,
                                      cardNumber, cardExpiryDate, feeToCharge,
                                      cvv, userType);
        }
        registeredUsersList.add(newUser);
        System.out.println(userType + " User " + fullName + " has been registered successfully.");
        return newUser;
    }

    public void addUser(String email) {
        System.out.println("You're not our registered user. Please consider registering.");
    }

    public void removeUser(String emailAddress) {
        System.out.println("User with email " + emailAddress + " has been removed.");
    }

    public void updateUser(String emailAddress) {
        System.out.println("User information for " + emailAddress + " has been updated.");
    }
}

}