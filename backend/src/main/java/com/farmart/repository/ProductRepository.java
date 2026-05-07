package com.farmart.repository;

import com.farmart.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Repository interface for Product entity
 * Provides database operations for product management including search and filtering
 * 
 * @author FarmArt Team
 * @version 1.0.0
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    /**
     * Find products by seller ID
     * @param sellerId The seller user ID
     * @return List of products by the seller
     */
    List<Product> findBySellerId(Long sellerId);
    
    /**
     * Find products by category
     * @param category The product category
     * @return List of products in the specified category
     */
    List<Product> findByCategory(Product.ProductCategory category);
    
    /**
     * Find active products
     * @return List of active products
     */
    List<Product> findByActiveTrue();

    Page<Product> findByActiveTrue(Pageable pageable);
    
    /**
     * Find products by seller and active status
     * @param sellerId The seller user ID
     * @param active The active status
     * @return List of active products by the seller
     */
    List<Product> findBySellerIdAndActive(Long sellerId, Boolean active);
    
    /**
     * Find products by category and active status
     * @param category The product category
     * @param active The active status
     * @return List of active products in the specified category
     */
    List<Product> findByCategoryAndActive(Product.ProductCategory category, Boolean active);
    
    /**
     * Search products by name (case-insensitive)
     * @param name The product name to search for
     * @return List of products matching the name
     */
    @Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Product> findByNameContainingIgnoreCase(@Param("name") String name);
    
    /**
     * Search products by name or description (case-insensitive)
     * @param searchTerm The search term
     * @return List of products matching the search term
     */
    @Query("SELECT p FROM Product p WHERE " +
           "LOWER(p.name) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(p.description) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Product> findByNameOrDescriptionContainingIgnoreCase(@Param("searchTerm") String searchTerm);
    
    /**
     * Find products within a price range
     * @param minPrice Minimum price
     * @param maxPrice Maximum price
     * @return List of products within the price range
     */
    @Query("SELECT p FROM Product p WHERE p.price BETWEEN :minPrice AND :maxPrice")
    List<Product> findByPriceBetween(@Param("minPrice") BigDecimal minPrice, 
                                     @Param("maxPrice") BigDecimal maxPrice);
    
    /**
     * Find products with stock available
     * @return List of products with stock > 0
     */
    @Query("SELECT p FROM Product p WHERE p.stockQuantity > 0")
    List<Product> findAvailableProducts();
    
    /**
     * Find products by brand name
     * @param brandName The brand name
     * @return List of products by brand
     */
    List<Product> findByBrandNameIgnoreCase(String brandName);
    
    /**
     * Count products by seller
     * @param seller The seller user
     * @return Number of products by the seller
     */
    @Query("SELECT COUNT(p) FROM Product p WHERE p.seller.id = :sellerId")
    long countBySellerId(@Param("sellerId") Long sellerId);
    
    /**
     * Count products by category
     * @param category The product category
     * @return Number of products in the category
     */
    long countByCategory(Product.ProductCategory category);
}
