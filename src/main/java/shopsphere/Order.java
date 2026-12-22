package main.java.shopsphere;

import java.util.List;
import java.math.BigDecimal;

public class Order {
    private String orderId;
    private Customer customer;
    private List<OrderItem> orderItems;
    private BigDecimal totalAmount;
    private OrderStatus status;

    public Order(String orderId, Customer customer, List<OrderItem> orderItems, BigDecimal totalAmount, OrderStatus status) {
        this.orderId = orderId;
        this.customer = customer;
        this.orderItems = orderItems;
        this.totalAmount = totalAmount;
        this.status = status;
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
        return totalAmount;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal calculateTotalAmount() {
        BigDecimal total = BigDecimal.ZERO;
        for (OrderItem item : orderItems) {
            total = total.add(item.getLineTotal());
        }
        return total;
    }
}
