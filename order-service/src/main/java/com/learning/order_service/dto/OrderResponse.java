package com.learning.order_service.dto;

import com.learning.order_service.model.Customer;

import java.util.List;

public class OrderResponse {
    private String id;
    private String orderName;
    private double price;
    private int quantity;
    private List<Customer> customer;

    public OrderResponse() {
    }

    public OrderResponse(String id, String orderName, double price, int quantity, List<Customer> customer) {
        this.id = id;
        this.orderName = orderName;
        this.price = price;
        this.quantity = quantity;
        this.customer = customer;
    }

    public String getId() {
        return id;
    }

    public String getOrderName() {
        return orderName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public List<Customer> getCustomer() {
        return customer;
    }
}
