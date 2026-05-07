package com.farmart.repository;

import com.farmart.entity.CropOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository interface for CropOrder entity
 * Provides database operations for crop order management including search and filtering
 * 
 * @author FarmArt Team
 * @version 1.0.0
 */
@Repository
public interface CropOrderRepository extends JpaRepository<CropOrder, Long> {
    
    /**
     * Find crop orders by buyer
     * @param buyerId The buyer user ID
     * @return List of crop orders by the buyer
     */
    List<CropOrder> findByBuyerId(Long buyerId);
    
    /**
     * Find crop orders by crop
     * @param cropId The crop ID
     * @return List of crop orders for the specified crop
     */
    List<CropOrder> findByCropId(Long cropId);
    
    /**
     * Find crop orders by seller (through crop)
     * @param sellerId The seller user ID
     * @return List of crop orders for crops sold by the seller
     */
    @Query("SELECT co FROM CropOrder co WHERE co.crop.seller.id = :sellerId")
    List<CropOrder> findByCropSellerId(@Param("sellerId") Long sellerId);
    
    /**
     * Find crop orders by status
     * @param status The crop order status
     * @return List of crop orders with the specified status
     */
    List<CropOrder> findByStatus(CropOrder.CropOrderStatus status);
    
    /**
     * Find crop orders by payment status
     * @param paymentStatus The payment status
     * @return List of crop orders with the specified payment status
     */
    List<CropOrder> findByPaymentStatus(CropOrder.PaymentStatus paymentStatus);
    
    /**
     * Find crop orders by buyer and status
     * @param buyerId The buyer user ID
     * @param status The crop order status
     * @return List of crop orders by buyer with specified status
     */
    List<CropOrder> findByBuyerIdAndStatus(Long buyerId, CropOrder.CropOrderStatus status);
    
    /**
     * Find crop orders by order number
     * @param orderNumber The order number
     * @return Optional containing the crop order if found
     */
    java.util.Optional<CropOrder> findByOrderNumber(String orderNumber);
    
    /**
     * Find crop orders within a date range
     * @param startDate Start date
     * @param endDate End date
     * @return List of crop orders within the date range
     */
    @Query("SELECT co FROM CropOrder co WHERE co.orderDate BETWEEN :startDate AND :endDate")
    List<CropOrder> findCropOrdersBetweenDates(@Param("startDate") LocalDateTime startDate, 
                                                @Param("endDate") LocalDateTime endDate);
    
    /**
     * Find recent crop orders
     * @param sinceDate The date to look back from
     * @return List of recent crop orders
     */
    @Query("SELECT co FROM CropOrder co WHERE co.orderDate >= :sinceDate ORDER BY co.orderDate DESC")
    List<CropOrder> findRecentCropOrders(@Param("sinceDate") LocalDateTime sinceDate);
    
    /**
     * Find crop orders by total amount range
     * @param minAmount Minimum total amount
     * @param maxAmount Maximum total amount
     * @return List of crop orders within the amount range
     */
    @Query("SELECT co FROM CropOrder co WHERE co.totalAmount BETWEEN :minAmount AND :maxAmount")
    List<CropOrder> findByTotalAmountBetween(@Param("minAmount") java.math.BigDecimal minAmount, 
                                             @Param("maxAmount") java.math.BigDecimal maxAmount);
    
    /**
     * Count crop orders by buyer
     * @param buyerId The buyer user ID
     * @return Number of crop orders by the buyer
     */
    long countByBuyerId(Long buyerId);
    
    /**
     * Count crop orders by seller (through crop)
     * @param sellerId The seller user ID
     * @return Number of crop orders for crops sold by the seller
     */
    @Query("SELECT COUNT(co) FROM CropOrder co WHERE co.crop.seller.id = :sellerId")
    long countByCropSellerId(@Param("sellerId") Long sellerId);
    
    /**
     * Count crop orders by status
     * @param status The crop order status
     * @return Number of crop orders with the specified status
     */
    long countByStatus(CropOrder.CropOrderStatus status);
    
    /**
     * Count crop orders by payment status
     * @param paymentStatus The payment status
     * @return Number of crop orders with the specified payment status
     */
    long countByPaymentStatus(CropOrder.PaymentStatus paymentStatus);
    
    /**
     * Find pending crop orders
     * @return List of pending crop orders
     */
    @Query("SELECT co FROM CropOrder co WHERE co.status = 'PENDING' ORDER BY co.orderDate ASC")
    List<CropOrder> findPendingCropOrders();
    
    /**
     * Find crop orders requiring attention (pending payment or processing)
     * @return List of crop orders requiring attention
     */
    @Query("SELECT co FROM CropOrder co WHERE co.status IN ('PENDING', 'PROCESSING') OR co.paymentStatus = 'PENDING'")
    List<CropOrder> findCropOrdersRequiringAttention();
    
    /**
     * Calculate total crop revenue in date range
     * @param startDate Start date
     * @param endDate End date
     * @return Total crop revenue
     */
    @Query("SELECT COALESCE(SUM(co.totalAmount), 0) FROM CropOrder co WHERE co.orderDate BETWEEN :startDate AND :endDate AND co.paymentStatus = 'COMPLETED'")
    java.math.BigDecimal calculateCropRevenueBetweenDates(@Param("startDate") LocalDateTime startDate, 
                                                          @Param("endDate") LocalDateTime endDate);
    
    /**
     * Find crop orders by crop type
     * @param cropType The crop type
     * @return List of crop orders for the specified crop type
     */
    @Query("SELECT co FROM CropOrder co WHERE co.crop.cropType = :cropType")
    List<CropOrder> findByCropCropType(@Param("cropType") com.farmart.entity.Crop.CropType cropType);
}
