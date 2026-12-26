package shopsphere;

import java.util.List;
import java.util.Objects;
import java.math.BigDecimal;

public class Order {
    private final String orderId;
    private final Customer customer;
    private final List<OrderItem> orderItems;
    private OrderStatus status;

    public Order(String orderId, Customer customer, List<OrderItem> orderItems, OrderStatus status) {
        this.orderId = Objects.requireNonNull(orderId);
        this.customer = Objects.requireNonNull(customer);
        this.orderItems = List.copyOf(Objects.requireNonNull(orderItems));
        this.status = Objects.requireNonNull(status);
    }

    public String getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    public BigDecimal getTotalAmount() {
        return calculateTotalAmount();
    }

    public OrderStatus getStatus() {
        return status;
    }

    public BigDecimal calculateTotalAmount() {
        BigDecimal total = BigDecimal.ZERO;
        
        for (OrderItem item : orderItems) {
            total = total.add(item.getLineTotal());
        }
        return total;
    }
}
