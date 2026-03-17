package bai1;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Tạo sản phẩm
        Product p1 = new Product("P01", "Laptop", 1000);
        Product p2 = new Product("P02", "Mouse", 50);

        List<Product> products = Arrays.asList(p1, p2);

        // Tạo khách hàng
        Customer customer = new Customer(
                "Nguyen Van A",
                "a@example.com",
                "Hanoi"
        );

        // Tạo đơn hàng
        Order order = new Order("O01", customer, products);

        // Tính tổng tiền
        OrderCalculator calculator = new OrderCalculator();
        double total = calculator.calculateTotal(order);
        order.setTotal(total);

        // Lưu đơn hàng
        OrderRepository repository = new OrderRepository();
        repository.save(order);

        // Gửi email
        EmailService emailService = new EmailService();
        emailService.sendOrderConfirmation(order);

        // Hiển thị kết quả
        System.out.println("Order processed successfully!");
        System.out.println("Total amount: " + order.getTotal());
    }
}
