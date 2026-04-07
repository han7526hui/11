import java.time.LocalDate;
import java.util.Scanner;

public class UserRegistration {
   String fullName;
   String emailAddress;
   String dateOfBirth;
   long cardNumber;
   String cardProvider;
   String cardExpiryDate;
   double feeToCharge;
   int cvv;
   String userType;
   boolean emailValid;
   boolean minorAndBirthday;
   boolean minor;
   boolean ageValid;
   boolean cardNumberValid;
   boolean cardStillValid;
   boolean validCVV;
   Scanner scanner;
   LocalDate dob;

   public UserRegistration() {
        scanner = new Scanner(System.in);
    }

public void registration(){
    System.out.println("Welcome to the ERyder Registration.");
    System.out.println("Here are your two options:");
    System.out.println("1. Register as a Regular User");
    System.out.println("2. Register as a VIP User");
    System.out.println("Please enter your choice (1 or 2):");

     String choice = scanner.nextLine().trim();
    
    if (choice.equals("1")) {
        userType = "Regular User";
    } else {
        userType = "VIP User";
  }

  
  System.out.print("Please enter your full name:");
        this.fullName = scanner.nextLine().trim();

        System.out.print("Please enter ypur email address:");
        emailAddress = scanner.nextLine().trim();
        emailValid = analyzeEmail(emailAddress);

        System.out.print("Please enter your date of birth:YYYY-MM-DD");
        dateOfBirth = scanner.nextLine().trim();
        System.out.println("Please enter your credit card number.（Only Visa、MasterCard、American Express is accepted):");
      
        while (!scanner.hasNextLong()) {
            System.out.print("The card number must be digits only. Please re-enter：");
            scanner.next();
        }

        this.cardNumber = scanner.nextLong();
        scanner.nextLine(); 
        this.cardNumberValid = analyzeCardNumber(this.cardNumber);
    }

    private boolean analyzeEmail(String email) {
        if (email.contains("@") && email.contains(".") 
                && !email.startsWith("@") && !email.endsWith(".")
                && email.indexOf("@") < email.lastIndexOf(".")) {
            return true;
        } else {
            System.out.println("Invalid email format.");
            return false;
        }
    }

    private boolean analyzeCardNumber(long cardNum) {
        String cardStr = String.valueOf(cardNum);
      
        if (cardStr.length() == 16 && cardStr.startsWith("4")) {
            this.cardProvider = "Visa";
            return true;
        }
       
        else if (cardStr.length() == 16 && cardStr.startsWith("5") 
                && Integer.parseInt(cardStr.substring(1,2)) >=1 && Integer.parseInt(cardStr.substring(1,2)) <=5) {
            this.cardProvider = "MasterCard";
            return true;
        }
       
        else if (cardStr.length() == 15 && (cardStr.startsWith("34") || cardStr.startsWith("37"))) {
            this.cardProvider = "American Express";
            return true;
        } else {
            System.out.println("Invalid card number.Only Visa、MasterCard、American Express is accepted");
            return false;
        }
    }

}

