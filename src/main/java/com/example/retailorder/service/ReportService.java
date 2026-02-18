package com.example.retailorder.service;

import com.example.retailorder.dto.CustomerPurchaseDto;
import com.example.retailorder.dto.SalesReportDto;
import com.example.retailorder.dto.TopProductDto;
import com.example.retailorder.model.Customer;
import com.example.retailorder.model.Order;
import com.example.retailorder.model.OrderItem;
import com.example.retailorder.repository.CustomerRepository;
import com.example.retailorder.repository.OrderItemRepository;
import com.example.retailorder.repository.OrderRepository;
import com.example.retailorder.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReportService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;

    // Constructor injection
    public ReportService(OrderRepository orderRepository,
                        OrderItemRepository orderItemRepository,
                        ProductRepository productRepository,
                        CustomerRepository customerRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.productRepository = productRepository;
        this.customerRepository = customerRepository;
    }

    @Transactional(readOnly = true)
    public SalesReportDto getSalesReport(LocalDate fromDate, LocalDate toDate) {
        LocalDateTime startDateTime = fromDate.atStartOfDay();
        LocalDateTime endDateTime = toDate.atTime(LocalTime.MAX);

        List<Order> orders = orderRepository.findByOrderDateBetween(startDateTime, endDateTime)
                .stream()
                .filter(order -> !"CANCELLED".equals(order.getStatus()))
                .collect(Collectors.toList());

        long totalOrders = orders.size();
        long totalItemsSold = 0;
        BigDecimal totalRevenue = BigDecimal.ZERO;

        for (Order order : orders) {
            totalRevenue = totalRevenue.add(order.getTotalAmount());
            
            for (OrderItem item : order.getOrderItems()) {
                totalItemsSold += item.getQuantity();
            }
        }

        return new SalesReportDto(fromDate, toDate, totalOrders, totalItemsSold, totalRevenue);
    }

    @Transactional(readOnly = true)
    public List<TopProductDto> getTopSellingProducts(LocalDate fromDate, LocalDate toDate, int limit) {
        LocalDateTime startDateTime = fromDate.atStartOfDay();
        LocalDateTime endDateTime = toDate.atTime(LocalTime.MAX);

        List<Object[]> results = orderItemRepository.findTopSellingProducts(startDateTime, endDateTime);
        
        List<TopProductDto> topProducts = new ArrayList<>();
        int count = 0;
        
        for (Object[] result : results) {
            if (count >= limit) break;
            
            Long productId = (Long) result[0];
            Long totalSold = (Long) result[1];
            BigDecimal totalRevenue = (BigDecimal) result[2];
            
            productRepository.findById(productId).ifPresent(product -> {
                TopProductDto dto = new TopProductDto(
                    product.getId(),
                    product.getProductCode(),
                    product.getName(),
                    product.getCategory() != null ? product.getCategory().getName() : "Uncategorized",
                    totalSold,
                    totalRevenue
                );
                topProducts.add(dto);
            });
            
            count++;
        }
        
        return topProducts;
    }

    @Transactional(readOnly = true)
    public CustomerPurchaseDto getCustomerPurchaseHistory(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        
        List<Order> customerOrders = orderRepository.findByCustomerId(customerId)
                .stream()
                .filter(order -> !"CANCELLED".equals(order.getStatus()))
                .collect(Collectors.toList());
        
        long totalOrders = customerOrders.size();
        BigDecimal totalSpent = BigDecimal.ZERO;
        LocalDateTime lastOrderDate = null;
        
        for (Order order : customerOrders) {
            totalSpent = totalSpent.add(order.getTotalAmount());
            
            if (lastOrderDate == null || order.getOrderDate().isAfter(lastOrderDate)) {
                lastOrderDate = order.getOrderDate();
            }
        }
        
        CustomerPurchaseDto dto = new CustomerPurchaseDto(
            customer.getId(),
            customer.getFullName(),
            customer.getEmail(),
            totalOrders,
            totalSpent,
            lastOrderDate
        );
        
        // Add order numbers
        customerOrders.forEach(order -> dto.addOrderNumber(order.getOrderNumber()));
        
        return dto;
    }

    @Transactional(readOnly = true)
    public List<Object[]> getRevenueByCategory(LocalDate fromDate, LocalDate toDate) {
        LocalDateTime startDateTime = fromDate.atStartOfDay();
        LocalDateTime endDateTime = toDate.atTime(LocalTime.MAX);
        
        // This is a custom query that would need to be implemented
        // For now, returning empty list - you can implement this query in OrderItemRepository
        return new ArrayList<>();
    }

    @Transactional(readOnly = true)
    public SalesReportDto getDailySalesReport(LocalDate date) {
        return getSalesReport(date, date);
    }
}