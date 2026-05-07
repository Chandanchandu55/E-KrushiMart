package com.farmart.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Blog entity representing informational articles about weather and market prices
 * This entity stores blog posts written by users or administrators
 * 
 * @author FarmArt Team
 * @version 1.0.0
 */
@Entity
@Table(name = "blogs")
public class Blog {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Blog title is required")
    @Size(max = 200, message = "Title must not exceed 200 characters")
    @Column(nullable = false)
    private String title;
    
    @NotBlank(message = "Blog content is required")
    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;
    
    @Column(length = 500)
    private String summary;
    
    @Column(name = "featured_image", length = 500)
    private String featuredImage;
    
    @Column(name = "author_name", length = 100)
    private String authorName;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BlogCategory category;
    
    @Column(name = "view_count", nullable = false)
    private Long viewCount = 0L;
    
    @Column(nullable = false)
    private Boolean published = false;
    
    @Column(name = "published_at")
    private LocalDateTime publishedAt;
    
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Many-to-one relationship with User (author)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private User user;
    
    /**
     * Default constructor
     */
    public Blog() {
        this.createdAt = LocalDateTime.now();
    }
    
    /**
     * Constructor with essential fields
     */
    public Blog(String title, String content, String summary, BlogCategory category, User user) {
        this();
        this.title = title;
        this.content = content;
        this.summary = summary;
        this.category = category;
        this.user = user;
        this.authorName = user.getFullName();
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public String getSummary() {
        return summary;
    }
    
    public void setSummary(String summary) {
        this.summary = summary;
    }
    
    public String getFeaturedImage() {
        return featuredImage;
    }
    
    public void setFeaturedImage(String featuredImage) {
        this.featuredImage = featuredImage;
    }
    
    public String getAuthorName() {
        return authorName;
    }
    
    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }
    
    public BlogCategory getCategory() {
        return category;
    }
    
    public void setCategory(BlogCategory category) {
        this.category = category;
    }
    
    public Long getViewCount() {
        return viewCount;
    }
    
    public void setViewCount(Long viewCount) {
        this.viewCount = viewCount;
    }
    
    public Boolean getPublished() {
        return published;
    }
    
    public void setPublished(Boolean published) {
        this.published = published;
        if (published && this.publishedAt == null) {
            this.publishedAt = LocalDateTime.now();
        }
    }
    
    public LocalDateTime getPublishedAt() {
        return publishedAt;
    }
    
    public void setPublishedAt(LocalDateTime publishedAt) {
        this.publishedAt = publishedAt;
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
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    /**
     * Method to increment view count
     */
    public void incrementViewCount() {
        this.viewCount++;
    }
    
    /**
     * Pre-update method to set the updated timestamp
     */
    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
    
    /**
     * Enum for blog categories
     */
    public enum BlogCategory {
        WEATHER,        // Weather updates and forecasts
        MARKET_PRICE,   // Market price information
        FARMING_TIPS,   // Farming techniques and tips
        CROP_INFO,      // Crop-specific information
        POLICY,         // Agricultural policies
        SUCCESS_STORIES, // Farmer success stories
        TECHNOLOGY,     // Agricultural technology
        OTHER          // Other categories
    }
}
