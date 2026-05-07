package com.farmart.service;

import com.farmart.entity.Product;
import com.farmart.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Product Service class for FarmArt application
 * Provides business logic for product management operations
 * 
 * @author FarmArt Team
 * @version 1.0.0
 */
@Service
@Transactional
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    /**
     * Create a new product
     * @param product Product object to create
     * @return Created product object
     */
    public Product createProduct(@NonNull Product product) {
        return productRepository.save(product);
    }

    /**
     * Get product by ID
     * @param id Product ID
     * @return Optional containing product if found
     */
    @Transactional(readOnly = true)
    public Optional<Product> getProductById(@NonNull Long id) {
        return productRepository.findById(id);
    }

    /**
     * Update product information
     * @param id Product ID
     * @param productDetails Updated product details
     * @return Updated product object
     */
    public Product updateProduct(@NonNull Long id, @NonNull Product productDetails) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        
        // Update product details
        product.setName(productDetails.getName());
        product.setDescription(productDetails.getDescription());
        product.setPrice(productDetails.getPrice());
        product.setStockQuantity(productDetails.getStockQuantity());
        product.setImageUrl(productDetails.getImageUrl());
        product.setCategory(productDetails.getCategory());
        product.setBrandName(productDetails.getBrandName());
        product.setSku(productDetails.getSku());
        product.setActive(productDetails.getActive());
        
        return productRepository.save(product);
    }

    /**
     * Delete product
     * @param id Product ID
     */
    public void deleteProduct(@NonNull Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        
        productRepository.delete(product);
    }

    /**
     * Get all products
     * @return List of all products
     */
    @Transactional(readOnly = true)
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /**
     * Get all active products
     * @return List of active products
     */
    @Transactional(readOnly = true)
    public List<Product> getActiveProducts() {
        return productRepository.findByActiveTrue();
    }

    /**
     * Get products by seller
     * @param sellerId Seller user ID
     * @return List of products by the seller
     */
    @Transactional(readOnly = true)
    public List<Product> getProductsBySeller(Long sellerId) {
        return productRepository.findBySellerId(sellerId);
    }

    /**
     * Get active products by seller
     * @param sellerId Seller user ID
     * @return List of active products by the seller
     */
    @Transactional(readOnly = true)
    public List<Product> getActiveProductsBySeller(Long sellerId) {
        return productRepository.findBySellerIdAndActive(sellerId, true);
    }

    /**
     * Get products by category
     * @param category Product category
     * @return List of products in the specified category
     */
    @Transactional(readOnly = true)
    public List<Product> getProductsByCategory(Product.ProductCategory category) {
        return productRepository.findByCategory(category);
    }

    /**
     * Get active products by category
     * @param category Product category
     * @return List of active products in the specified category
     */
    @Transactional(readOnly = true)
    public List<Product> getActiveProductsByCategory(Product.ProductCategory category) {
        return productRepository.findByCategoryAndActive(category, true);
    }

    /**
     * Search products by name
     * @param name Product name to search for
     * @return List of products matching the name
     */
    @Transactional(readOnly = true)
    public List<Product> searchProductsByName(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    /**
     * Search products by name or description
     * @param searchTerm Search term
     * @return List of products matching the search term
     */
    @Transactional(readOnly = true)
    public List<Product> searchProducts(String searchTerm) {
        return productRepository.findByNameOrDescriptionContainingIgnoreCase(searchTerm);
    }

    /**
     * Get products within price range
     * @param minPrice Minimum price
     * @param maxPrice Maximum price
     * @return List of products within the price range
     */
    @Transactional(readOnly = true)
    public List<Product> getProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }

    /**
     * Get available products (with stock)
     * @return List of products with available stock
     */
    @Transactional(readOnly = true)
    public List<Product> getAvailableProducts() {
        return productRepository.findAvailableProducts();
    }

    /**
     * Get products by brand
     * @param brandName Brand name
     * @return List of products by brand
     */
    @Transactional(readOnly = true)
    public List<Product> getProductsByBrand(String brandName) {
        return productRepository.findByBrandNameIgnoreCase(brandName);
    }

    /**
     * Update product stock
     * @param id Product ID
     * @param quantity New stock quantity
     */
    public void updateProductStock(Long id, Integer quantity) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        
        product.setStockQuantity(quantity);
        productRepository.save(product);
    }

    /**
     * Reduce product stock (after order)
     * @param id Product ID
     * @param quantity Quantity to reduce
     */
    public void reduceProductStock(Long id, Integer quantity) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        
        if (product.getStockQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock for product: " + product.getName());
        }
        
        product.setStockQuantity(product.getStockQuantity() - quantity);
        productRepository.save(product);
    }

    /**
     * Activate/deactivate product
     * @param id Product ID
     * @param active Active status
     */
    public void updateProductStatus(Long id, Boolean active) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        
        product.setActive(active);
        productRepository.save(product);
    }

    /**
     * Count products by seller
     * @param sellerId Seller user ID
     * @return Number of products by the seller
     */
    @Transactional(readOnly = true)
    public long countProductsBySeller(Long sellerId) {
        return productRepository.countBySellerId(sellerId);
    }

    /**
     * Count products by category
     * @param category Product category
     * @return Number of products in the category
     */
    @Transactional(readOnly = true)
    public long countProductsByCategory(Product.ProductCategory category) {
        return productRepository.countByCategory(category);
    }

    /**
     * Get paginated products
     * @param pageable Pageable object
     * @return Page of products
     */
    @Transactional(readOnly = true)
    public Page<Product> getPagedProducts(@NonNull Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    /**
     * Get paginated active products
     * @param pageable Pageable object
     * @return Page of active products
     */
    @Transactional(readOnly = true)
    public Page<Product> getPaginatedActiveProducts(Pageable pageable) {
        return productRepository.findByActiveTrue(pageable);
    }
}
