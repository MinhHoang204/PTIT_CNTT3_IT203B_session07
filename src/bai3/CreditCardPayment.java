package bai3;

public class CreditCardPayment implements CardPayable {
    @Override
    public void processCreditCard(double amount) {
        System.out.println("Processing Credit Card payment: " + amount);
    }
}