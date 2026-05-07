package com.farmart.repository;

import com.farmart.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository interface for Order entity
 * Provides database operations for order management including search and filtering
 * 
 * @author FarmArt Team
 * @version 1.0.0
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    
    /**
     * Find orders by customer
     * @param customerId The customer user ID
     * @return List of orders by the customer
     */
    List<Order> findByCustomerId(Long customerId);
    
    /**
     * Find orders by status
     * @param status The order status
     * @return List of orders with the specified status
     */
    List<Order> findByStatus(Order.OrderStatus status);
    
    /**
     * Find orders by payment status
     * @param paymentStatus The payment status
     * @return List of orders with the specified payment status
     */
    List<Order> findByPaymentStatus(Order.PaymentStatus paymentStatus);
    
    /**
     * Find orders by customer and status
     * @param customerId The customer user ID
     * @param status The order status
     * @return List of orders by customer with specified status
     */
    List<Order> findByCustomerIdAndStatus(Long customerId, Order.OrderStatus status);
    
    /**
     * Find orders by order number
     * @param orderNumber The order number
     * @return Optional containing the order if found
     */
    java.util.Optional<Order> findByOrderNumber(String orderNumber);
    
    /**
     * Find orders within a date range
     * @param startDate Start date
     * @param endDate End date
     * @return List of orders within the date range
     */
    @Query("SELECT o FROM Order o WHERE o.orderDate BETWEEN :startDate AND :endDate")
    List<Order> findOrdersBetweenDates(@Param("startDate") LocalDateTime startDate, 
                                       @Param("endDate") LocalDateTime endDate);
    
    /**
     * Find recent orders
     * @param sinceDate The date to look back from
     * @return List of recent orders
     */
    @Query("SELECT o FROM Order o WHERE o.orderDate >= :sinceDate ORDER BY o.orderDate DESC")
    List<Order> findRecentOrders(@Param("sinceDate") LocalDateTime sinceDate);
    
    /**
     * Find orders by total amount range
     * @param minAmount Minimum total amount
     * @param maxAmount Maximum total amount
     * @return List of orders within the amount range
     */
    @Query("SELECT o FROM Order o WHERE o.totalAmount BETWEEN :minAmount AND :maxAmount")
    List<Order> findByTotalAmountBetween(@Param("minAmount") java.math.BigDecimal minAmount, 
                                         @Param("maxAmount") java.math.BigDecimal maxAmount);
    
    /**
     * Count orders by customer
     * @param customerId The customer user ID
     * @return Number of orders by the customer
     */
    long countByCustomerId(Long customerId);
    
    /**
     * Count orders by status
     * @param status The order status
     * @return Number of orders with the specified status
     */
    long countByStatus(Order.OrderStatus status);
    
    /**
     * Count orders by payment status
     * @param paymentStatus The payment status
     * @return Number of orders with the specified payment status
     */
    long countByPaymentStatus(Order.PaymentStatus paymentStatus);
    
    /**
     * Find pending orders
     * @return List of pending orders
     */
    @Query("SELECT o FROM Order o WHERE o.status = 'PENDING' ORDER BY o.orderDate ASC")
    List<Order> findPendingOrders();
    
    /**
     * Find orders requiring attention (pending payment or processing)
     * @return List of orders requiring attention
     */
    @Query("SELECT o FROM Order o WHERE o.status IN ('PENDING', 'PROCESSING') OR o.paymentStatus = 'PENDING'")
    List<Order> findOrdersRequiringAttention();
    
    /**
     * Calculate total revenue in date range
     * @param startDate Start date
     * @param endDate End date
     * @return Total revenue
     */
    @Query("SELECT COALESCE(SUM(o.totalAmount), 0) FROM Order o WHERE o.orderDate BETWEEN :startDate AND :endDate AND o.paymentStatus = 'COMPLETED'")
    java.math.BigDecimal calculateRevenueBetweenDates(@Param("startDate") LocalDateTime startDate, 
                                                      @Param("endDate") LocalDateTime endDate);
}
