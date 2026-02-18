package com.example.retailorder.dto;

import java.math.BigDecimal;

public class TopProductDto {
    
    private Long productId;
    private String productCode;
    private String productName;
    private String categoryName;
    private long totalQuantitySold;
    private BigDecimal totalRevenue;

    // Default constructor
    public TopProductDto() {
    }

    // Parameterized constructor
    public TopProductDto(Long productId, String productCode, String productName, 
                         String categoryName, long totalQuantitySold, BigDecimal totalRevenue) {
        this.productId = productId;
        this.productCode = productCode;
        this.productName = productName;
        this.categoryName = categoryName;
        this.totalQuantitySold = totalQuantitySold;
        this.totalRevenue = totalRevenue;
    }

    // Getters
    public Long getProductId() {
        return productId;
    }

    public String getProductCode() {
        return productCode;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public long getTotalQuantitySold() {
        return totalQuantitySold;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    // Setters
    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public void setTotalQuantitySold(long totalQuantitySold) {
        this.totalQuantitySold = totalQuantitySold;
    }

    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
}