package bai3;

public class CODPayment implements CODPayable {
    @Override
    public void processCOD(double amount) {
        System.out.println("Processing COD payment: " + amount);
    }
}