package bai1;

public class EmailService {
    public void sendOrderConfirmation(Order order) {
        System.out.println("Email sent to: " + order.getCustomer().getEmail());
        System.out.println("Order " + order.getOrderId() + " confirmed. Total: " + order.getTotal());
    }
}
