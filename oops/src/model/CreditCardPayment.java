package model;

public class CreditCardPayment implements PaymentMethod {

    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        String last4 = cardNumber.substring(cardNumber.length() - 4);
        System.out.println("Paid " + amount + " using Credit Card ending with " + last4);
    }
}