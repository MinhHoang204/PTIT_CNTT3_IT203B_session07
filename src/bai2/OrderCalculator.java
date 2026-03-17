package bai2;
import bai1.Order;
import bai1.Product;

public class OrderCalculator {
    private DiscountStrategy discountStrategy;
    public OrderCalculator(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double calculateTotal(Order order) {
        double total = 0;
        for (Product p : order.getProducts()) {
            total += p.getPrice();
        }
        return discountStrategy.applyDiscount(total);
    }
}
