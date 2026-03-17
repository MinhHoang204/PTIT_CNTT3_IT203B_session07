package bai5;

import java.util.List;
public class Order {
    private String id;
    private Customer customer;
    private List<OrderItem> items;
    private double total;

    public Order(String id, Customer customer, List<OrderItem> items) {
        this.id = id;
        this.customer = customer;
        this.items = items;
    }

    public List<OrderItem> getItems() { return items; }
    public Customer getCustomer() { return customer; }
    public String getId() { return id; }

    public void setTotal(double total) { this.total = total; }
    public double getTotal() { return total; }
}
