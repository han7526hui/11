public class RegularUser extends  RegisteredUsers{
    public RegularUser() {
        super();
    }

    public RegularUser(String fullName, String emailAddress, String dateOfBirth,
                       String cardNumber, String cardExpiryDate, String feeToCharge,
                       String cvv, String userType) {
        super(fullName, emailAddress, dateOfBirth, cardNumber, cardExpiryDate,
                feeToCharge, cvv, userType);
    }
    
    @Override
    public double calculateFare(double baseFare) {
        return super.calculateFare(baseFare);
    }

    @Override
    public void displayUserType() {
        super.displayUserType();
    }
}