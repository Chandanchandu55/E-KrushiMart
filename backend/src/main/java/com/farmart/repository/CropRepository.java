package com.farmart.repository;

import com.farmart.entity.Crop;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository interface for Crop entity
 * Provides database operations for crop management including search and filtering
 * 
 * @author FarmArt Team
 * @version 1.0.0
 */
@Repository
public interface CropRepository extends JpaRepository<Crop, Long> {
    
    /**
     * Find crops by seller
     * @param sellerId The seller user ID
     * @return List of crops by the seller
     */
    List<Crop> findBySellerId(Long sellerId);
    
    /**
     * Find crops by crop type
     * @param cropType The crop type
     * @return List of crops of the specified type
     */
    List<Crop> findByCropType(Crop.CropType cropType);
    
    /**
     * Find available crops
     * @return List of available crops
     */
    List<Crop> findByAvailableTrue();

    Page<Crop> findByAvailableTrue(Pageable pageable);
    
    /**
     * Find crops by seller and available status
     * @param sellerId The seller user ID
     * @param available The available status
     * @return List of available crops by the seller
     */
    List<Crop> findBySellerIdAndAvailable(Long sellerId, Boolean available);
    
    /**
     * Find crops by crop type and available status
     * @param cropType The crop type
     * @param available The available status
     * @return List of available crops of the specified type
     */
    List<Crop> findByCropTypeAndAvailable(Crop.CropType cropType, Boolean available);
    
    /**
     * Search crops by crop name (case-insensitive)
     * @param cropName The crop name to search for
     * @return List of crops matching the name
     */
    @Query("SELECT c FROM Crop c WHERE LOWER(c.cropName) LIKE LOWER(CONCAT('%', :cropName, '%'))")
    List<Crop> findByCropNameContainingIgnoreCase(@Param("cropName") String cropName);
    
    /**
     * Search crops by name or description (case-insensitive)
     * @param searchTerm The search term
     * @return List of crops matching the search term
     */
    @Query("SELECT c FROM Crop c WHERE " +
           "LOWER(c.cropName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(c.description) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Crop> findByCropNameOrDescriptionContainingIgnoreCase(@Param("searchTerm") String searchTerm);
    
    /**
     * Find crops within a price range
     * @param minPrice Minimum price per unit
     * @param maxPrice Maximum price per unit
     * @return List of crops within the price range
     */
    @Query("SELECT c FROM Crop c WHERE c.pricePerUnit BETWEEN :minPrice AND :maxPrice")
    List<Crop> findByPricePerUnitBetween(@Param("minPrice") BigDecimal minPrice, 
                                         @Param("maxPrice") BigDecimal maxPrice);
    
    /**
     * Find crops by location
     * @param location The location to search for
     * @return List of crops from the specified location
     */
    @Query("SELECT c FROM Crop c WHERE LOWER(c.location) LIKE LOWER(CONCAT('%', :location, '%'))")
    List<Crop> findByLocationContainingIgnoreCase(@Param("location") String location);
    
    /**
     * Find organic certified crops
     * @return List of organic certified crops
     */
    List<Crop> findByOrganicCertifiedTrue();
    
    /**
     * Find crops by quality grade
     * @param qualityGrade The quality grade
     * @return List of crops with the specified quality grade
     */
    List<Crop> findByQualityGrade(String qualityGrade);
    
    /**
     * Find crops by unit type
     * @param unitType The unit type
     * @return List of crops with the specified unit type
     */
    List<Crop> findByUnitType(Crop.UnitType unitType);
    
    /**
     * Find recently harvested crops
     * @param days Number of days to look back
     * @return List of recently harvested crops
     */
    @Query("SELECT c FROM Crop c WHERE c.harvestDate >= :sinceDate")
    List<Crop> findRecentlyHarvestedCrops(@Param("sinceDate") LocalDateTime sinceDate);
    
    /**
     * Find crops expiring soon
     * @param beforeDate The date before which crops expire
     * @return List of crops expiring before the specified date
     */
    @Query("SELECT c FROM Crop c WHERE c.expiryDate <= :beforeDate AND c.available = true")
    List<Crop> findCropsExpiringBefore(@Param("beforeDate") LocalDateTime beforeDate);
    
    /**
     * Count crops by seller
     * @param sellerId The seller user ID
     * @return Number of crops by the seller
     */
    long countBySellerId(Long sellerId);
    
    /**
     * Count crops by crop type
     * @param cropType The crop type
     * @return Number of crops of the specified type
     */
    long countByCropType(Crop.CropType cropType);
    
    /**
     * Find available crops with minimum quantity
     * @param minQuantity Minimum available quantity
     * @return List of crops with at least the specified quantity
     */
    @Query("SELECT c FROM Crop c WHERE c.available = true AND c.availableQuantity >= :minQuantity")
    List<Crop> findAvailableCropsWithMinQuantity(@Param("minQuantity") BigDecimal minQuantity);
}
