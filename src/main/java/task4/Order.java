package task4;

import java.util.List;

public class Order {
    private String orderId;
    private String status;
    private List<OrderItem> items;

    public Order(String orderId, String status, List<OrderItem> items) {
        this.orderId = orderId;
        this.status = status;
        this.items = items;
    }

    public String getStatus() { return status; }
    public List<OrderItem> getItems() { return items; }
}