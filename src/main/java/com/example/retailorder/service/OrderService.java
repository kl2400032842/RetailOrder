package com.example.retailorder.service;

import com.example.retailorder.dto.OrderItemRequestDto;
import com.example.retailorder.dto.OrderRequestDto;
import com.example.retailorder.exception.InsufficientStockException;
import com.example.retailorder.exception.ResourceNotFoundException;
import com.example.retailorder.model.*;
import com.example.retailorder.repository.CustomerRepository;
import com.example.retailorder.repository.OrderRepository;
import com.example.retailorder.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;

    // Constructor injection
    public OrderService(OrderRepository orderRepository, 
                       ProductRepository productRepository, 
                       CustomerRepository customerRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.customerRepository = customerRepository;
    }

    @Transactional(readOnly = true)
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", id));
    }

    @Transactional(readOnly = true)
    public Order getOrderByNumber(String orderNumber) {
        return orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "number", orderNumber));
    }

    @Transactional(readOnly = true)
    public List<Order> getOrdersByCustomer(Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    @Transactional(readOnly = true)
    public List<Order> getOrdersByStatus(String status) {
        return orderRepository.findByStatus(status);
    }

    @Transactional(readOnly = true)
    public List<Order> getOrdersBetweenDates(LocalDateTime start, LocalDateTime end) {
        return orderRepository.findByOrderDateBetween(start, end);
    }

    @Transactional
    public Order createOrder(OrderRequestDto request) {
        // Validate customer
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "id", request.getCustomerId()));

        // Create new order
        Order order = new Order();
        order.setOrderNumber(generateOrderNumber());
        order.setCustomer(customer);
        order.setShippingAddress(request.getShippingAddress());
        order.setPaymentMode(request.getPaymentMode());
        order.setRemarks(request.getRemarks());
        order.setStatus("PENDING");

        BigDecimal totalAmount = BigDecimal.ZERO;

        // Process each order item
        for (OrderItemRequestDto itemDto : request.getItems()) {
            // Validate product
            Product product = productRepository.findById(itemDto.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product", "id", itemDto.getProductId()));

            // Check stock availability
            if (product.getStockQuantity() < itemDto.getQuantity()) {
                throw new InsufficientStockException(
                    product.getName(), 
                    itemDto.getQuantity(), 
                    product.getStockQuantity()
                );
            }

            // Create order item
            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(product);
            orderItem.setQuantity(itemDto.getQuantity());
            orderItem.setUnitPrice(product.getUnitPrice());
            orderItem.calculateLineTotal();

            // Add to order
            order.addOrderItem(orderItem);

            // Update total
            totalAmount = totalAmount.add(orderItem.getLineTotal());

            // Reduce stock
            product.setStockQuantity(product.getStockQuantity() - itemDto.getQuantity());
            productRepository.save(product);
        }

        order.setTotalAmount(totalAmount);
        
        return orderRepository.save(order);
    }

    @Transactional
    public Order updateOrderStatus(Long id, String status) {
        Order order = getOrderById(id);
        
        // Validate status transition
        validateStatusTransition(order.getStatus(), status);
        
        // If cancelling order, restore stock
        if ("CANCELLED".equals(status) && !"CANCELLED".equals(order.getStatus())) {
            restoreStockForOrder(order);
        }
        
        order.setStatus(status);
        return orderRepository.save(order);
    }

    @Transactional
    public void cancelOrder(Long id) {
        Order order = getOrderById(id);
        
        if ("CANCELLED".equals(order.getStatus())) {
            throw new IllegalStateException("Order is already cancelled");
        }
        
        // Restore stock
        restoreStockForOrder(order);
        
        // Update status
        order.setStatus("CANCELLED");
        orderRepository.save(order);
    }

    private void restoreStockForOrder(Order order) {
        for (OrderItem item : order.getOrderItems()) {
            Product product = item.getProduct();
            product.setStockQuantity(product.getStockQuantity() + item.getQuantity());
            productRepository.save(product);
        }
    }

    private void validateStatusTransition(String currentStatus, String newStatus) {
        // Define valid transitions
        boolean isValid = switch (currentStatus) {
            case "PENDING" -> List.of("CONFIRMED", "CANCELLED").contains(newStatus);
            case "CONFIRMED" -> List.of("SHIPPED", "CANCELLED").contains(newStatus);
            case "SHIPPED" -> List.of("DELIVERED", "CANCELLED").contains(newStatus);
            case "DELIVERED" -> false; // Cannot change delivered orders
            case "CANCELLED" -> false; // Cannot change cancelled orders
            default -> false;
        };
        
        if (!isValid) {
            throw new IllegalStateException(
                String.format("Invalid status transition from '%s' to '%s'", currentStatus, newStatus)
            );
        }
    }

    private String generateOrderNumber() {
        return "ORD-" + System.currentTimeMillis();
    }
}