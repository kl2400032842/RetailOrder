package com.example.retailorder.controller;

import com.example.retailorder.dto.CustomerPurchaseDto;
import com.example.retailorder.dto.SalesReportDto;
import com.example.retailorder.dto.TopProductDto;
import com.example.retailorder.service.ReportService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    // Constructor injection
    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/sales")
    public ResponseEntity<SalesReportDto> getSalesReport(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        SalesReportDto report = reportService.getSalesReport(from, to);
        return new ResponseEntity<>(report, HttpStatus.OK);
    }

    @GetMapping("/top-products")
    public ResponseEntity<List<TopProductDto>> getTopSellingProducts(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
            @RequestParam(defaultValue = "5") int limit) {
        List<TopProductDto> topProducts = reportService.getTopSellingProducts(from, to, limit);
        return new ResponseEntity<>(topProducts, HttpStatus.OK);
    }

    @GetMapping("/customer/{customerId}/purchases")
    public ResponseEntity<CustomerPurchaseDto> getCustomerPurchaseHistory(@PathVariable Long customerId) {
        CustomerPurchaseDto purchaseHistory = reportService.getCustomerPurchaseHistory(customerId);
        return new ResponseEntity<>(purchaseHistory, HttpStatus.OK);
    }

    @GetMapping("/revenue-by-category")
    public ResponseEntity<List<Object[]>> getRevenueByCategory(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        List<Object[]> revenueData = reportService.getRevenueByCategory(from, to);
        return new ResponseEntity<>(revenueData, HttpStatus.OK);
    }

    @GetMapping("/daily-sales")
    public ResponseEntity<SalesReportDto> getDailySalesReport(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        SalesReportDto report = reportService.getDailySalesReport(date);
        return new ResponseEntity<>(report, HttpStatus.OK);
    }
}