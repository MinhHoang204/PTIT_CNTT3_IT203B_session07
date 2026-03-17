package bai5;
import bai2.HolidayDiscount;
import bai3.MomoPayment;
import bai4.FileOrderRepository;
import bai4.NotificationService;
import bai4.OrderRepository;
import bai4.OrderService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.*;

public class Main {
    static List<Product> products = new ArrayList<>();
    static List<Customer> customers = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        OrderRepository repo = new FileOrderRepository();
        NotificationService notify = new EmailNotification();
        OrderService service = new OrderService(repo, notify);

        while (true) {
            System.out.println("\n1. Add Product");
            System.out.println("2. Add Customer");
            System.out.println("3. Create Order");
            System.out.println("4. View Orders");
            System.out.println("5. Revenue");
            System.out.println("0. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    products.add(new Product("P" + products.size(),
                            "Product" + products.size(), 100));
                    break;

                case 2:
                    customers.add(new Customer("User" + customers.size(),
                            "mail@gmail.com"));
                    break;

                case 3:
                    List<OrderItem> items = new ArrayList<>();
                    items.add(new OrderItem(products.get(0), 2));

                    Order order = new Order("O" + System.currentTimeMillis(),
                            customers.get(0), items);

                    DiscountStrategy discount = new HolidayDiscount();
                    PaymentMethod payment = new MomoPayment();

                    service.placeOrder(order, discount, payment);
                    break;

                case 4:
                    repo.findAll().forEach(o ->
                            System.out.println(o.getId() + " - " + o.getTotal()));
                    break;

                case 5:
                    System.out.println("Revenue: " + service.getRevenue());
                    break;

                case 0:
                    return;
            }
        }
    }
}
