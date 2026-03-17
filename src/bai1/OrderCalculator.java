package bai1;
import java.util.ArrayList;
import java.util.List;

public class OrderCalculator {
    private List<Order> orders = new ArrayList<>();

    public void save(Order order) {
        orders.add(order);
        System.out.println("Order saved: " + order.getOrderId());
    }

    public List<Order> findAll() {
        return orders;
    }
}
