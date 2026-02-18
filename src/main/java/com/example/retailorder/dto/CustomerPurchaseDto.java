package com.example.retailorder.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CustomerPurchaseDto {
    
    private Long customerId;
    private String customerName;
    private String customerEmail;
    private long totalOrders;
    private BigDecimal totalSpent;
    private LocalDateTime lastOrderDate;
    private List<String> orderNumbers = new ArrayList<>();

    // Default constructor
    public CustomerPurchaseDto() {
    }

    // Parameterized constructor
    public CustomerPurchaseDto(Long customerId, String customerName, String customerEmail,
                               long totalOrders, BigDecimal totalSpent, LocalDateTime lastOrderDate) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.totalOrders = totalOrders;
        this.totalSpent = totalSpent;
        this.lastOrderDate = lastOrderDate;
    }

    // Getters
    public Long getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public long getTotalOrders() {
        return totalOrders;
    }

    public BigDecimal getTotalSpent() {
        return totalSpent;
    }

    public LocalDateTime getLastOrderDate() {
        return lastOrderDate;
    }

    public List<String> getOrderNumbers() {
        return orderNumbers;
    }

    // Setters
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public void setTotalOrders(long totalOrders) {
        this.totalOrders = totalOrders;
    }

    public void setTotalSpent(BigDecimal totalSpent) {
        this.totalSpent = totalSpent;
    }

    public void setLastOrderDate(LocalDateTime lastOrderDate) {
        this.lastOrderDate = lastOrderDate;
    }

    public void setOrderNumbers(List<String> orderNumbers) {
        this.orderNumbers = orderNumbers;
    }

    // Helper method
    public void addOrderNumber(String orderNumber) {
        this.orderNumbers.add(orderNumber);
    }
}