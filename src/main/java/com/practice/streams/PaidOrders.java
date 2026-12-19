package com.microservices.smsservice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class StreamApi {
    private int id;
    private String status;

    public StreamApi(int id, String status) {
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
    
    public static List<Integer> getPaidOrdersId(List<StreamApi> orders) {

    
        return orders.stream()
        .filter(order -> "PAID".equalsIgnoreCase(order.getStatus()))
        .map(StreamApi :: getId)
        .distinct()
        .collect(Collectors.toList());
    }
    
    public static void main(String[] args) {
        List<StreamApi> orders = Arrays.asList(
            new StreamApi(1, "PAID"),
            new StreamApi(2, "UNPAID"),
            new StreamApi(3, "PAID"),
            new StreamApi(4, "PENDING"),
            new StreamApi(5, "PAID"),
            new StreamApi(1, "PAID") // Duplicate ID to test distinct
        );
        List<Integer> paidOrdersId = getPaidOrdersId(orders);
        System.out.println("Paid Orders IDs: " + paidOrdersId);
    }
}
