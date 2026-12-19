package com.practice.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Order {
    private int id;
    private String status;

    public Order(int id, String status) {
        this.id = id;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

}
public class PaidOrders {
    
    public static List<Integer> getPaidOrdersId(List<Order> orders) {

    
        return orders.stream()
        .filter(order -> "PAID".equalsIgnoreCase(order.getStatus()))
        .map(Order :: getId)
        .distinct()
        .collect(Collectors.toList());
    }
    
    public static void main(String[] args) {
        List<Order> orders = Arrays.asList(
            new Order(1, "PAID"),
            new Order(2, "UNPAID"),
            new Order(3, "PAID"),
            new Order(4, "PENDING"),
            new Order(5, "PAID"),
            new Order(1, "PAID") // Duplicate ID to test distinct
        );
        List<Integer> paidOrdersId = getPaidOrdersId(orders);
        System.out.println("Paid Orders IDs: " + paidOrdersId);
    }
}
