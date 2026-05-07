package com.farmart.controller;

import com.farmart.entity.Crop;
import com.farmart.service.CropService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Crop Controller for FarmArt application
 * Handles crop management operations including CRUD, search, and filtering
 * 
 * @author FarmArt Team
 * @version 1.0.0
 */
@RestController
@RequestMapping("/crops")
@CrossOrigin(origins = "*", maxAge = 3600)
public class CropController {

    @Autowired
    private CropService cropService;

    /**
     * Get all crops (paginated)
     * @param page Page number (default: 0)
     * @param size Page size (default: 10)
     * @param sort Sort field (default: id)
     * @param direction Sort direction (default: desc)
     * @return Paginated list of crops
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllCrops(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "desc") String direction) {
        
        try {
            Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? 
                Sort.Direction.DESC : Sort.Direction.ASC;
            Sort sortObj = Sort.by(new Sort.Order(sortDirection, sort));
            Pageable pageable = PageRequest.of(page, size, sortObj);
            
            Page<Crop> crops = cropService.getPaginatedCrops(pageable);
            
            Map<String, Object> response = new HashMap<>();
            response.put("crops", crops.getContent());
            response.put("currentPage", crops.getNumber());
            response.put("totalItems", crops.getTotalElements());
            response.put("totalPages", crops.getTotalPages());
            response.put("pageSize", crops.getSize());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error retrieving crops: " + e.getMessage()));
        }
    }

    /**
     * Get all available crops (public endpoint)
     * @param page Page number (default: 0)
     * @param size Page size (default: 10)
     * @param sort Sort field (default: id)
     * @param direction Sort direction (default: desc)
     * @return Paginated list of available crops
     */
    @GetMapping("/public")
    public ResponseEntity<Map<String, Object>> getAvailableCrops(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "desc") String direction) {
        
        try {
            Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? 
                Sort.Direction.DESC : Sort.Direction.ASC;
            Sort sortObj = Sort.by(new Sort.Order(sortDirection, sort));
            Pageable pageable = PageRequest.of(page, size, sortObj);
            
            Page<Crop> crops = cropService.getPaginatedAvailableCrops(pageable);
            
            Map<String, Object> response = new HashMap<>();
            response.put("crops", crops.getContent());
            response.put("currentPage", crops.getNumber());
            response.put("totalItems", crops.getTotalElements());
            response.put("totalPages", crops.getTotalPages());
            response.put("pageSize", crops.getSize());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error retrieving crops: " + e.getMessage()));
        }
    }

    /**
     * Get crop by ID
     * @param id Crop ID
     * @return Crop details
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getCropById(@PathVariable Long id) {
        try {
            Optional<Crop> crop = cropService.getCropById(id);
            
            if (crop.isPresent()) {
                return ResponseEntity.ok(crop.get());
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error retrieving crop: " + e.getMessage()));
        }
    }

    /**
     * Helper method to create error response
     */
    private Map<String, Object> createErrorResponse(String message) {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("error", message);
        errorResponse.put("timestamp", LocalDateTime.now());
        return errorResponse;
    }

    /**
     * Create new crop (Farmer only)
     * @param crop Crop details
     * @return Created crop
     */
    @PostMapping
    @PreAuthorize("hasRole('FARMER') or hasRole('ADMIN')")
    public ResponseEntity<?> createCrop(@Valid @RequestBody Crop crop) {
        try {
            Crop newCrop = cropService.createCrop(crop);
            return ResponseEntity.status(HttpStatus.CREATED).body(newCrop);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(createErrorResponse("Error creating crop: " + e.getMessage()));
        }
    }

    /**
     * Update crop (Farmer/Owner only)
     * @param id Crop ID
     * @param cropDetails Updated crop details
     * @return Updated crop
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('FARMER') or hasRole('ADMIN')")
    public ResponseEntity<?> updateCrop(@PathVariable Long id, @Valid @RequestBody Crop cropDetails) {
        try {
            Crop updatedCrop = cropService.updateCrop(id, cropDetails);
            return ResponseEntity.ok(updatedCrop);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(createErrorResponse("Error updating crop: " + e.getMessage()));
        }
    }

    /**
     * Delete crop (Farmer/Owner or Admin only)
     * @param id Crop ID
     * @return Success message
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('FARMER') or hasRole('ADMIN')")
    public ResponseEntity<?> deleteCrop(@PathVariable Long id) {
        try {
            cropService.deleteCrop(id);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Crop deleted successfully");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(createErrorResponse("Error deleting crop: " + e.getMessage()));
        }
    }

    /**
     * Search crops by name or description
     * @param searchTerm Search term
     * @return Search results
     */
    @GetMapping("/search")
    public ResponseEntity<?> searchCrops(@RequestParam String searchTerm) {
        try {
            List<Crop> crops = cropService.searchCrops(searchTerm);
            
            Map<String, Object> response = new HashMap<>();
            response.put("crops", crops);
            response.put("searchTerm", searchTerm);
            response.put("count", crops.size());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error searching crops: " + e.getMessage()));
        }
    }

    /**
     * Get crops by type
     * @param cropType Crop type
     * @return List of crops of specified type
     */
    @GetMapping("/type/{cropType}")
    public ResponseEntity<?> getCropsByType(@PathVariable Crop.CropType cropType) {
        try {
            List<Crop> crops = cropService.getAvailableCropsByType(cropType);
            return ResponseEntity.ok(crops);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error retrieving crops by type: " + e.getMessage()));
        }
    }

    /**
     * Get crops by seller
     * @param sellerId Seller ID
     * @return List of crops by seller
     */
    @GetMapping("/seller/{sellerId}")
    public ResponseEntity<?> getCropsBySeller(@PathVariable Long sellerId) {
        try {
            List<Crop> crops = cropService.getAvailableCropsBySeller(sellerId);
            return ResponseEntity.ok(crops);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error retrieving crops by seller: " + e.getMessage()));
        }
    }

    /**
     * Get crops by price range
     * @param minPrice Minimum price
     * @param maxPrice Maximum price
     * @return List of crops within price range
     */
    @GetMapping("/price-range")
    public ResponseEntity<?> getCropsByPriceRange(
            @RequestParam BigDecimal minPrice,
            @RequestParam BigDecimal maxPrice) {
        
        try {
            List<Crop> crops = cropService.getCropsByPriceRange(minPrice, maxPrice);
            return ResponseEntity.ok(crops);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error retrieving crops by price range: " + e.getMessage()));
        }
    }

    /**
     * Get crops by location
     * @param location Location to search for
     * @return List of crops from specified location
     */
    @GetMapping("/location")
    public ResponseEntity<?> getCropsByLocation(@RequestParam String location) {
        try {
            List<Crop> crops = cropService.getCropsByLocation(location);
            return ResponseEntity.ok(crops);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error retrieving crops by location: " + e.getMessage()));
        }
    }

    /**
     * Get organic certified crops
     * @return List of organic certified crops
     */
    @GetMapping("/organic")
    public ResponseEntity<?> getOrganicCrops() {
        try {
            List<Crop> crops = cropService.getOrganicCrops();
            return ResponseEntity.ok(crops);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error retrieving organic crops: " + e.getMessage()));
        }
    }

    /**
     * Get crops by quality grade
     * @param qualityGrade Quality grade
     * @return List of crops with specified quality grade
     */
    @GetMapping("/grade/{qualityGrade}")
    public ResponseEntity<?> getCropsByQualityGrade(@PathVariable String qualityGrade) {
        try {
            List<Crop> crops = cropService.getCropsByQualityGrade(qualityGrade);
            return ResponseEntity.ok(crops);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error retrieving crops by quality grade: " + e.getMessage()));
        }
    }

    /**
     * Get recently harvested crops
     * @param days Number of days to look back (default: 7)
     * @return List of recently harvested crops
     */
    @GetMapping("/recent")
    public ResponseEntity<?> getRecentlyHarvestedCrops(
            @RequestParam(defaultValue = "7") int days) {
        
        try {
            List<Crop> crops = cropService.getRecentlyHarvestedCrops(days);
            return ResponseEntity.ok(crops);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error retrieving recently harvested crops: " + e.getMessage()));
        }
    }

    /**
     * Get crops expiring soon
     * @param days Number of days ahead to check (default: 30)
     * @return List of crops expiring within specified days
     */
    @GetMapping("/expiring")
    public ResponseEntity<?> getCropsExpiringSoon(
            @RequestParam(defaultValue = "30") int days) {
        
        try {
            List<Crop> crops = cropService.getCropsExpiringSoon(days);
            return ResponseEntity.ok(crops);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error retrieving crops expiring soon: " + e.getMessage()));
        }
    }
}
