package com.example.retailorder.dto;

public class OrderItemRequestDto {
    
    private Long productId;
    private int quantity;

    // Default constructor
    public OrderItemRequestDto() {
    }

    // Parameterized constructor
    public OrderItemRequestDto(Long productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }

    // Getters
    public Long getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    // Setters
    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}