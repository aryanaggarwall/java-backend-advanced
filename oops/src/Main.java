
import model.CreditCardPayment;
import model.UpiPayment;
import service.PaymentProcessor;

public class Main {

    public static void main(String[] args) {

        PaymentProcessor processor = new PaymentProcessor();

        // Credit Card Payment
        CreditCardPayment cardPayment = new CreditCardPayment("1234567812345678");
        processor.process(cardPayment, 1000);

        // UPI Payment
        UpiPayment upiPayment = new UpiPayment("user@upi");
        processor.process(upiPayment, 500);
    }
}