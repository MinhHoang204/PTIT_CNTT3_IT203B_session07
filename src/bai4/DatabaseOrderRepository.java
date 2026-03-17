package bai4;

import bai1.Order;
import java.util.ArrayList;
import java.util.List;

public class DatabaseOrderRepository implements OrderRepository {
    private List<Order> orders = new ArrayList<>();

    @Override
    public void save(Order order) {
        orders.add(order);
        System.out.println("Saved order to DATABASE: " + order.getOrderId());
    }

    @Override
    public List<Order> findAll() {
        return orders;
    }
}