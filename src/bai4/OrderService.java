package bai4;
import bai1.Order;

public class OrderService {
    private OrderRepository orderRepository;
    private NotificationService notificationService;
    // Inject qua constructor
    public OrderService(OrderRepository orderRepository,
                        NotificationService notificationService) {
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
    }

    public void placeOrder(Order order) {
        orderRepository.save(order);

        notificationService.send(
                "Order " + order.getOrderId() + " placed successfully!",
                order.getCustomer().getEmail()
        );
    }
}