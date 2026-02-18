package com.example.retailorder.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class SalesReportDto {
    
    private LocalDate fromDate;
    private LocalDate toDate;
    private long totalOrders;
    private long totalItemsSold;
    private BigDecimal totalRevenue;
    private BigDecimal averageOrderValue;

    // Default constructor
    public SalesReportDto() {
    }

    // Parameterized constructor
    public SalesReportDto(LocalDate fromDate, LocalDate toDate, long totalOrders, 
                          long totalItemsSold, BigDecimal totalRevenue) {
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.totalOrders = totalOrders;
        this.totalItemsSold = totalItemsSold;
        this.totalRevenue = totalRevenue;
        if (totalOrders > 0) {
            this.averageOrderValue = totalRevenue.divide(BigDecimal.valueOf(totalOrders), 2, BigDecimal.ROUND_HALF_UP);
        } else {
            this.averageOrderValue = BigDecimal.ZERO;
        }
    }

    // Getters
    public LocalDate getFromDate() {
        return fromDate;
    }

    public LocalDate getToDate() {
        return toDate;
    }

    public long getTotalOrders() {
        return totalOrders;
    }

    public long getTotalItemsSold() {
        return totalItemsSold;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public BigDecimal getAverageOrderValue() {
        return averageOrderValue;
    }

    // Setters
    public void setFromDate(LocalDate fromDate) {
        this.fromDate = fromDate;
    }

    public void setToDate(LocalDate toDate) {
        this.toDate = toDate;
    }

    public void setTotalOrders(long totalOrders) {
        this.totalOrders = totalOrders;
    }

    public void setTotalItemsSold(long totalItemsSold) {
        this.totalItemsSold = totalItemsSold;
    }

    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public void setAverageOrderValue(BigDecimal averageOrderValue) {
        this.averageOrderValue = averageOrderValue;
    }
}