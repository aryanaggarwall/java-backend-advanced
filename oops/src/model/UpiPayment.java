package model;

public class UpiPayment implements PaymentMethod {

    private String upiId;

    public UpiPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void pay(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        System.out.println("Paid " + amount + " using UPI ID " + upiId);
    }
}