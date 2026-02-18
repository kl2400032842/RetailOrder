package com.example.retailorder.repository;

import com.example.retailorder.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    
    Optional<Customer> findByEmail(String email);
    
    Optional<Customer> findByCustomerCode(String customerCode);
    
    List<Customer> findByIsActiveTrue();
    
    List<Customer> findByLastNameContainingIgnoreCase(String lastName);
    
    boolean existsByEmail(String email);
}