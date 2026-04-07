public class VIPUser extends RegisteredUsers{
    public VIPUser() {
        super();
    }

    public VIPUser(String fullName, String emailAddress, String dateOfBirth,
                   String cardNumber, String cardExpiryDate, String feeToCharge,
                   String cvv, String userType) {
        super(fullName, emailAddress, dateOfBirth, cardNumber, cardExpiryDate,
              feeToCharge, cvv, userType);
    }

    @Override
    public double calculateFare(double baseFare) {
        return baseFare * 0.8;
    }

    @Override
    public void displayUserType() {
        System.out.println("VIP User");
    }
}
