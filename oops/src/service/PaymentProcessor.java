package service;

import model.PaymentMethod;

public class PaymentProcessor {

    public void process(PaymentMethod method, double amount) {
        method.pay(amount);
    }
}