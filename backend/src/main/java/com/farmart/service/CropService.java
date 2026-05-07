package com.farmart.service;

import com.farmart.entity.Crop;
import com.farmart.repository.CropRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Crop Service class for FarmArt application
 * Provides business logic for crop management operations
 * 
 * @author FarmArt Team
 * @version 1.0.0
 */
@Service
@Transactional
public class CropService {

    @Autowired
    private CropRepository cropRepository;

    /**
     * Create a new crop
     * @param crop Crop object to create
     * @return Created crop object
     */
    public Crop createCrop(@NonNull Crop crop) {
        return cropRepository.save(crop);
    }

    /**
     * Get crop by ID
     * @param id Crop ID
     * @return Optional containing crop if found
     */
    @Transactional(readOnly = true)
    public Optional<Crop> getCropById(@NonNull Long id) {
        return cropRepository.findById(id);
    }

    /**
     * Update crop information
     * @param id Crop ID
     * @param cropDetails Updated crop details
     * @return Updated crop object
     */
    public Crop updateCrop(@NonNull Long id, @NonNull Crop cropDetails) {
        Crop crop = cropRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Crop not found with id: " + id));
        
        // Update crop details
        crop.setCropName(cropDetails.getCropName());
        crop.setDescription(cropDetails.getDescription());
        crop.setPricePerUnit(cropDetails.getPricePerUnit());
        crop.setAvailableQuantity(cropDetails.getAvailableQuantity());
        crop.setUnitType(cropDetails.getUnitType());
        crop.setCropType(cropDetails.getCropType());
        crop.setHarvestDate(cropDetails.getHarvestDate());
        crop.setExpiryDate(cropDetails.getExpiryDate());
        crop.setLocation(cropDetails.getLocation());
        crop.setOrganicCertified(cropDetails.getOrganicCertified());
        crop.setQualityGrade(cropDetails.getQualityGrade());
        crop.setImageUrl(cropDetails.getImageUrl());
        crop.setAvailable(cropDetails.getAvailable());
        
        return cropRepository.save(crop);
    }

    /**
     * Delete crop
     * @param id Crop ID
     */
    public void deleteCrop(@NonNull Long id) {
        Crop crop = cropRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Crop not found with id: " + id));
        
        cropRepository.delete(crop);
    }

    /**
     * Get all crops
     * @return List of all crops
     */
    @Transactional(readOnly = true)
    public List<Crop> getAllCrops() {
        return cropRepository.findAll();
    }

    /**
     * Get all available crops
     * @return List of available crops
     */
    @Transactional(readOnly = true)
    public List<Crop> getAvailableCrops() {
        return cropRepository.findByAvailableTrue();
    }

    /**
     * Get crops by seller
     * @param sellerId Seller user ID
     * @return List of crops by the seller
     */
    @Transactional(readOnly = true)
    public List<Crop> getCropsBySeller(Long sellerId) {
        return cropRepository.findBySellerId(sellerId);
    }

    /**
     * Get available crops by seller
     * @param sellerId Seller user ID
     * @return List of available crops by the seller
     */
    @Transactional(readOnly = true)
    public List<Crop> getAvailableCropsBySeller(Long sellerId) {
        return cropRepository.findBySellerIdAndAvailable(sellerId, true);
    }

    /**
     * Get crops by crop type
     * @param cropType Crop type
     * @return List of crops of the specified type
     */
    @Transactional(readOnly = true)
    public List<Crop> getCropsByType(Crop.CropType cropType) {
        return cropRepository.findByCropType(cropType);
    }

    /**
     * Get available crops by crop type
     * @param cropType Crop type
     * @return List of available crops of the specified type
     */
    @Transactional(readOnly = true)
    public List<Crop> getAvailableCropsByType(Crop.CropType cropType) {
        return cropRepository.findByCropTypeAndAvailable(cropType, true);
    }

    /**
     * Search crops by name
     * @param cropName Crop name to search for
     * @return List of crops matching the name
     */
    @Transactional(readOnly = true)
    public List<Crop> searchCropsByName(String cropName) {
        return cropRepository.findByCropNameContainingIgnoreCase(cropName);
    }

    /**
     * Search crops by name or description
     * @param searchTerm Search term
     * @return List of crops matching the search term
     */
    @Transactional(readOnly = true)
    public List<Crop> searchCrops(String searchTerm) {
        return cropRepository.findByCropNameOrDescriptionContainingIgnoreCase(searchTerm);
    }

    /**
     * Get crops within price range
     * @param minPrice Minimum price per unit
     * @param maxPrice Maximum price per unit
     * @return List of crops within the price range
     */
    @Transactional(readOnly = true)
    public List<Crop> getCropsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return cropRepository.findByPricePerUnitBetween(minPrice, maxPrice);
    }

    /**
     * Get crops by location
     * @param location Location to search for
     * @return List of crops from the specified location
     */
    @Transactional(readOnly = true)
    public List<Crop> getCropsByLocation(String location) {
        return cropRepository.findByLocationContainingIgnoreCase(location);
    }

    /**
     * Get organic certified crops
     * @return List of organic certified crops
     */
    @Transactional(readOnly = true)
    public List<Crop> getOrganicCrops() {
        return cropRepository.findByOrganicCertifiedTrue();
    }

    /**
     * Get crops by quality grade
     * @param qualityGrade Quality grade
     * @return List of crops with the specified quality grade
     */
    @Transactional(readOnly = true)
    public List<Crop> getCropsByQualityGrade(String qualityGrade) {
        return cropRepository.findByQualityGrade(qualityGrade);
    }

    /**
     * Get crops by unit type
     * @param unitType Unit type
     * @return List of crops with the specified unit type
     */
    @Transactional(readOnly = true)
    public List<Crop> getCropsByUnitType(Crop.UnitType unitType) {
        return cropRepository.findByUnitType(unitType);
    }

    /**
     * Get recently harvested crops
     * @param days Number of days to look back
     * @return List of recently harvested crops
     */
    @Transactional(readOnly = true)
    public List<Crop> getRecentlyHarvestedCrops(int days) {
        LocalDateTime sinceDate = LocalDateTime.now().minusDays(days);
        return cropRepository.findRecentlyHarvestedCrops(sinceDate);
    }

    /**
     * Get crops expiring soon
     * @param days Number of days ahead to check
     * @return List of crops expiring within the specified days
     */
    @Transactional(readOnly = true)
    public List<Crop> getCropsExpiringSoon(int days) {
        LocalDateTime beforeDate = LocalDateTime.now().plusDays(days);
        return cropRepository.findCropsExpiringBefore(beforeDate);
    }

    /**
     * Update crop available quantity
     * @param id Crop ID
     * @param quantity New available quantity
     */
    public void updateCropQuantity(@NonNull Long id, BigDecimal quantity) {
        Crop crop = cropRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Crop not found with id: " + id));
        
        crop.setAvailableQuantity(quantity);
        cropRepository.save(crop);
    }

    /**
     * Reduce crop available quantity (after order)
     * @param id Crop ID
     * @param quantity Quantity to reduce
     */
    public void reduceCropQuantity(@NonNull Long id, BigDecimal quantity) {
        Crop crop = cropRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Crop not found with id: " + id));
        
        if (crop.getAvailableQuantity().compareTo(quantity) < 0) {
            throw new RuntimeException("Insufficient quantity for crop: " + crop.getCropName());
        }
        
        crop.setAvailableQuantity(crop.getAvailableQuantity().subtract(quantity));
        cropRepository.save(crop);
    }

    /**
     * Activate/deactivate crop
     * @param id Crop ID
     * @param available Available status
     */
    public void updateCropStatus(Long id, Boolean available) {
        Crop crop = cropRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Crop not found with id: " + id));
        
        crop.setAvailable(available);
        cropRepository.save(crop);
    }

    /**
     * Count crops by seller
     * @param sellerId Seller user ID
     * @return Number of crops by the seller
     */
    @Transactional(readOnly = true)
    public long countCropsBySeller(Long sellerId) {
        return cropRepository.countBySellerId(sellerId);
    }

    /**
     * Count crops by crop type
     * @param cropType Crop type
     * @return Number of crops of the specified type
     */
    @Transactional(readOnly = true)
    public long countCropsByType(Crop.CropType cropType) {
        return cropRepository.countByCropType(cropType);
    }

    /**
     * Get paginated crops
     * @param pageable Pageable object
     * @return Page of crops
     */
    @Transactional(readOnly = true)
    public Page<Crop> getPaginatedCrops(@NonNull Pageable pageable) {
        return cropRepository.findAll(pageable);
    }

    /**
     * Get paginated available crops
     * @param pageable Pageable object
     * @return Page of available crops
     */
    @Transactional(readOnly = true)
    public Page<Crop> getPaginatedAvailableCrops(Pageable pageable) {
        return cropRepository.findByAvailableTrue(pageable);
    }
}
