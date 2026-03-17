package bai3;

public class MomoPayment implements EWalletPayable {
    @Override
    public void processMomo(double amount) {
        System.out.println("Processing MoMo payment: " + amount);
    }
}
