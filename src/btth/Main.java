package btth;

public class Main {
    public static void main(String[] args){
        Database database = new Database();
        PaymentMethod paymentMethod = new CreditCard();
        Notification notification = new SMSSender();
    }
}
