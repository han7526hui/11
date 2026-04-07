public class Main {
    public static void main(String[] args) {
        eRyder bike = new eRyder();

        bike.printBikeDetails();
        bike.ride(80, true);
        bike.printRideDetails(3);
        eRyder bike2 = new eRyder();
        bike2.printBikeDetails();
        bike2.ride(80, false);
        bike2.printRideDetails(20);

        Feedback feedback = new Feedback("Alexa", "Arya", "2933809204@qq.com");
     String sentence1 = "I was very satisfied with the service."; 
     String sentence2 = "The e-Bike is quite comfortable to ride."; 
     String sentence3 = "The battery life of the e-Bike is impressive.";
     String sentence4 = "The customer support was helpful and responsive.";
     String sentence5 = "I would recommend this e-Bike to my friends and family."; 
     feedback.assembleFeedback(sentence1, sentence2, sentence3, sentence4, sentence5);
     feedback.printFeedbackInfo();
     System.out.println(feedback);

    
     UserRegistration userReg = new UserRegistration();
        userReg.registration();
        System.out.println(userReg); 

    
        System.out.println("=== E-Bike Rental System (Refactored Version) ===");
    System.out.println("Starting program...\n");
    
    AdminPanel adminPanel = new AdminPanel(null);
    adminPanel.takeUserInput();
    BikeService bikeService = new BikeService();
    
    System.out.println("\nProgram exited normally.");

    }
}    