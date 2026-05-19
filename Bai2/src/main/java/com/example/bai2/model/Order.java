package com.example.bai2.model;

import java.util.UUID;

public class Order {
    private String orderId;
    private String customerName;
    private String address;
    private String productId;
    private int quantity;

    public Order(String customerName, String address, int quantity, String productId) {
        this.orderId = UUID.randomUUID().toString();
        this.customerName = customerName;
        this.address = address;
        this.quantity = quantity;
        this.productId = productId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
