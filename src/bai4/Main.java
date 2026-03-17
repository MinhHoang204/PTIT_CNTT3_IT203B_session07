package bai4;
import bai1.Customer;
import bai1.Order;
import bai1.Product;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Product p1 = new Product("P01", "Laptop", 1000);
        Customer customer = new Customer(
                "Nguyen Van A",
                "a@gmail.com",
                "Hanoi"
        );
        Order order = new Order("O01", customer, Arrays.asList(p1));

        // ===== Dùng File + Email =====
        OrderRepository fileRepo = new FileOrderRepository();
        NotificationService emailService = new EmailService();

        OrderService service1 = new OrderService(fileRepo, emailService);
        service1.placeOrder(order);

        System.out.println("-----");

        // ===== Dùng Database + SMS =====
        OrderRepository dbRepo = new DatabaseOrderRepository();
        NotificationService smsService = new SMSNotification();

        OrderService service2 = new OrderService(dbRepo, smsService);
        service2.placeOrder(order);
    }
}