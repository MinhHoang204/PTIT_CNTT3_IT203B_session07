package bai2;
import java.util.Arrays;
import java.util.List;
import bai1.Customer;
import bai1.Order;
import bai1.Product;

public class Main {
    public static void main(String[] args) {
        Product p1 = new Product("P01", "Laptop", 1000);
        Product p2 = new Product("P02", "Mouse", 50);
        List<Product> products = Arrays.asList(p1, p2);
        Customer customer = new Customer(
                "Nguyen Van A",
                "a@gmail.com",
                "Hanoi"
        );
        Order order = new Order("O01", customer, products);

        // Giảm theo %
        DiscountStrategy percentDiscount = new PercentageDiscount(10);
        OrderCalculator calc1 = new OrderCalculator(percentDiscount);
        System.out.println("10% Discount: " + calc1.calculateTotal(order));

        // Giảm cố định
        DiscountStrategy fixedDiscount = new FixedDiscount(100);
        OrderCalculator calc2 = new OrderCalculator(fixedDiscount);
        System.out.println("Fixed Discount: " + calc2.calculateTotal(order));

        // Không giảm
        DiscountStrategy noDiscount = new NoDiscount();
        OrderCalculator calc3 = new OrderCalculator(noDiscount);
        System.out.println("No Discount: " + calc3.calculateTotal(order));

        // Holiday Discount (15%)
        DiscountStrategy holidayDiscount = new HolidayDiscount();
        OrderCalculator calc4 = new OrderCalculator(holidayDiscount);
        System.out.println("Holiday Discount: " + calc4.calculateTotal(order));
    }
}
