package bai3;

public class Main {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();

        PaymentMethod cod = new CODPayment();
        PaymentMethod card = new CreditCardPayment();
        PaymentMethod momo = new MomoPayment();

        processor.processPayment(cod, 500);
        processor.processPayment(card, 1200);
        processor.processPayment(momo, 800);
    }
}
