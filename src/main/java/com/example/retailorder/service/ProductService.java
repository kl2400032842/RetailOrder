package com.example.retailorder.service;

import com.example.retailorder.exception.ResourceNotFoundException;
import com.example.retailorder.model.Category;
import com.example.retailorder.model.Product;
import com.example.retailorder.repository.CategoryRepository;
import com.example.retailorder.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    // Constructor injection
    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Transactional(readOnly = true)
    public List<Product> getAllActiveProducts() {
        return productRepository.findByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));
    }

    @Transactional(readOnly = true)
    public Product getProductByCode(String productCode) {
        return productRepository.findByProductCode(productCode)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "code", productCode));
    }

    @Transactional(readOnly = true)
    public List<Product> getProductsByCategory(Long categoryId) {
        return productRepository.findActiveProductsByCategory(categoryId);
    }

    @Transactional(readOnly = true)
    public List<Product> searchProducts(String keyword) {
        return productRepository.findByNameContainingIgnoreCase(keyword);
    }

    @Transactional
    public Product createProduct(Product product, Long categoryId) {
        // Check if product code exists
        if (productRepository.findByProductCode(product.getProductCode()).isPresent()) {
            throw new IllegalArgumentException("Product with code '" + product.getProductCode() + "' already exists");
        }
        
        // Set category
        if (categoryId != null) {
            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new ResourceNotFoundException("Category", "id", categoryId));
            product.setCategory(category);
        }
        
        product.setActive(true);
        return productRepository.save(product);
    }

    @Transactional
    public Product updateProduct(Long id, Product productDetails) {
        Product product = getProductById(id);
        
        product.setName(productDetails.getName());
        product.setDescription(productDetails.getDescription());
        product.setUnitPrice(productDetails.getUnitPrice());
        product.setBrand(productDetails.getBrand());
        
        return productRepository.save(product);
    }

    @Transactional
    public Product updateStock(Long id, int newQuantity) {
        Product product = getProductById(id);
        product.setStockQuantity(newQuantity);
        return productRepository.save(product);
    }

    @Transactional
    public Product adjustStock(Long id, int quantityChange) {
        Product product = getProductById(id);
        int newQuantity = product.getStockQuantity() + quantityChange;
        if (newQuantity < 0) {
            throw new IllegalArgumentException("Insufficient stock. Current stock: " + product.getStockQuantity());
        }
        product.setStockQuantity(newQuantity);
        return productRepository.save(product);
    }

    @Transactional
    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        product.setActive(false); // Soft delete
        productRepository.save(product);
    }
}