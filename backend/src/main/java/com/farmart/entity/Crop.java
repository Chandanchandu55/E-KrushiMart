package com.farmart.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Crop entity representing crops listed by farmers for sale
 * This entity stores crop information including pricing, quantity, and harvest details
 * 
 * @author FarmArt Team
 * @version 1.0.0
 */
@Entity
@Table(name = "crops")
public class Crop {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Crop name is required")
    @Size(max = 100, message = "Crop name must not exceed 100 characters")
    @Column(nullable = false)
    private String cropName;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @NotNull(message = "Price per unit is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    @Column(name = "price_per_unit", nullable = false, precision = 10, scale = 2)
    private BigDecimal pricePerUnit;
    
    @NotNull(message = "Available quantity is required")
    @DecimalMin(value = "0.01", message = "Quantity must be greater than 0")
    @Column(name = "available_quantity", nullable = false, precision = 12, scale = 3)
    private BigDecimal availableQuantity;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "unit_type", nullable = false)
    private UnitType unitType;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CropType cropType;
    
    @Column(name = "harvest_date")
    private LocalDateTime harvestDate;
    
    @Column(name = "expiry_date")
    private LocalDateTime expiryDate;
    
    @Column(name = "location", length = 200)
    private String location;
    
    @Column(name = "organic_certified")
    private Boolean organicCertified = false;
    
    @Column(name = "quality_grade", length = 10)
    private String qualityGrade;
    
    @Column(name = "image_url", length = 500)
    private String imageUrl;
    
    @Column(nullable = false)
    private Boolean available = true;
    
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Many-to-one relationship with User (seller)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seller_id", nullable = false)
    private User seller;
    
    // One-to-many relationship with CropOrders
    @OneToMany(mappedBy = "crop", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<CropOrder> cropOrders;
    
    /**
     * Default constructor
     */
    public Crop() {
        this.createdAt = LocalDateTime.now();
    }
    
    /**
     * Constructor with essential fields
     */
    public Crop(String cropName, String description, BigDecimal pricePerUnit, 
                 BigDecimal availableQuantity, UnitType unitType, CropType cropType, User seller) {
        this();
        this.cropName = cropName;
        this.description = description;
        this.pricePerUnit = pricePerUnit;
        this.availableQuantity = availableQuantity;
        this.unitType = unitType;
        this.cropType = cropType;
        this.seller = seller;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getCropName() {
        return cropName;
    }
    
    public void setCropName(String cropName) {
        this.cropName = cropName;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public BigDecimal getPricePerUnit() {
        return pricePerUnit;
    }
    
    public void setPricePerUnit(BigDecimal pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
    }
    
    public BigDecimal getAvailableQuantity() {
        return availableQuantity;
    }
    
    public void setAvailableQuantity(BigDecimal availableQuantity) {
        this.availableQuantity = availableQuantity;
    }
    
    public UnitType getUnitType() {
        return unitType;
    }
    
    public void setUnitType(UnitType unitType) {
        this.unitType = unitType;
    }
    
    public CropType getCropType() {
        return cropType;
    }
    
    public void setCropType(CropType cropType) {
        this.cropType = cropType;
    }
    
    public LocalDateTime getHarvestDate() {
        return harvestDate;
    }
    
    public void setHarvestDate(LocalDateTime harvestDate) {
        this.harvestDate = harvestDate;
    }
    
    public LocalDateTime getExpiryDate() {
        return expiryDate;
    }
    
    public void setExpiryDate(LocalDateTime expiryDate) {
        this.expiryDate = expiryDate;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public Boolean getOrganicCertified() {
        return organicCertified;
    }
    
    public void setOrganicCertified(Boolean organicCertified) {
        this.organicCertified = organicCertified;
    }
    
    public String getQualityGrade() {
        return qualityGrade;
    }
    
    public void setQualityGrade(String qualityGrade) {
        this.qualityGrade = qualityGrade;
    }
    
    public String getImageUrl() {
        return imageUrl;
    }
    
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    
    public Boolean getAvailable() {
        return available;
    }
    
    public void setAvailable(Boolean available) {
        this.available = available;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    public User getSeller() {
        return seller;
    }
    
    public void setSeller(User seller) {
        this.seller = seller;
    }
    
    /**
     * Pre-update method to set the updated timestamp
     */
    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
    
    /**
     * Enum for unit types for crop measurement
     */
    public enum UnitType {
        KILOGRAM,    // kg
        TON,         // ton
        QUINTAL,     // 100kg
        BAG,         // bag (varies by crop)
        BASKET,      // basket
        BUNCH,       // bunch (for vegetables)
        DOZEN,       // dozen
        PIECE,       // individual piece
        LITER,       // liter (for liquids)
        OTHER        // other unit
    }
    
    /**
     * Enum for crop categories
     */
    public enum CropType {
        GRAINS,      // Wheat, rice, corn, etc.
        VEGETABLES,  // All vegetables
        FRUITS,      // All fruits
        PULSES,      // Lentils, beans, peas
        OILSEEDS,    // Mustard, sunflower, etc.
        SPICES,      // Turmeric, chili, etc.
        FIBER,       // Cotton, jute, etc.
        SUGARCANE,   // Sugarcane
        OTHER        // Other crops
    }
}
