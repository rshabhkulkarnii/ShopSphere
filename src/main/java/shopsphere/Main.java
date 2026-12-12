package main.java.shopsphere;

import java.util.List;

public class Main {

    //readable order summary
    public static void printOrderSummary(Order order) {
        System.out.println("Order Summary:");
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Customer: " + order.getCustomer().getName() + " (" + order.getCustomer().getEmail() + ")");
        System.out.println("Status: " + order.getStatus());
        System.out.println("Items:");
        for (OrderItem item : order.getOrderItems()) {
            System.out.println("- " + item.getProduct().getProductName() + " x" + item.getQuantity() +
                    " @ Rs." + item.getPrice() + " each");
        }
        System.out.println("Total Amount: Rs." + order.getTotalAmount());
    }
    public static void main(String[] args) {
        System.out.println("Welcome to ShopSphere!");

        Customer customer = new Customer(101, "Rushabh", "rushabh@example.com");

        Product product1 = new Product(1, "Laptop", 1200.00, 10);
        Product product2 = new Product(2, "Smartphone", 800.00, 20);
        Product product3 = new Product(3, "Headphones", 150.00, 15);

        Order order = new Order(1001, customer, List.of(
                new OrderItem(product1, 1, product1.getPrice()),
                new OrderItem(product2, 2, product2.getPrice()),
                new OrderItem(product3, 1, product3.getPrice())
        ), 0.0, "Pending");

        double totalAmount = order.getOrderItems().stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();

        order.setTotalAmount(totalAmount);

        printOrderSummary(order);
    }
}
