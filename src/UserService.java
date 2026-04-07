import java.util.ArrayList;
import java.util.List;

public class UserService {
    private List<RegisteredUsers> registeredUsersList = new ArrayList<>();
    private UserRegistration userRegistration = new UserRegistration();

    public RegisteredUsers addNewUsers(String fullName, String emailAddress, String dateOfBirth,String cardNumber, String cardExpiryDate, String feeToCharge,String cvv, String userType) {
         RegisteredUsers newUser;
        if (userType.equalsIgnoreCase("VIP")) {
            newUser = new VIPUser(fullName, emailAddress, dateOfBirth, cardNumber, cardExpiryDate, feeToCharge,cvv, userType);
        } else {
            newUser = new RegularUser(fullName, emailAddress, dateOfBirth,cardNumber, cardExpiryDate, feeToCharge,cvv, userType);
        }
        registeredUsersList.add(newUser);
        System.out.println(userType + " User " + fullName + " has been registered successfully.");
        return newUser;
    }

    public void addUser() {
        System.out.println("You're not our registered user. Please consider registering.");
        userRegistration.registration();
    }

    public void removeUser(String emailAddress) {
        System.out.println("User with email " + emailAddress + " has been removed.");
    }

    public void updateUser(String emailAddress) {
        System.out.println("User information for " + emailAddress + " has been updated.");
    }

    public boolean retrieveUser(boolean isRegistered, String emailAddress) {
        if (isRegistered) {
            System.out.println("Welcome back, " + emailAddress + "!");
            return true;
        } else {
            addUser(); 
            return false;
        }
    }
}