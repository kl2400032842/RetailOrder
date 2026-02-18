package com.example.retailorder.dto;

import java.util.ArrayList;
import java.util.List;

public class OrderRequestDto {
    
    private Long customerId;
    private String shippingAddress;
    private String paymentMode;
    private String remarks;
    private List<OrderItemRequestDto> items = new ArrayList<>();

    // Default constructor
    public OrderRequestDto() {
    }

    // Parameterized constructor
    public OrderRequestDto(Long customerId, String shippingAddress, String paymentMode) {
        this.customerId = customerId;
        this.shippingAddress = shippingAddress;
        this.paymentMode = paymentMode;
    }

    // Getters
    public Long getCustomerId() {
        return customerId;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public String getRemarks() {
        return remarks;
    }

    public List<OrderItemRequestDto> getItems() {
        return items;
    }

    // Setters
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public void setItems(List<OrderItemRequestDto> items) {
        this.items = items;
    }
}