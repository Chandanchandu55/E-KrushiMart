package com.farmart.repository;

import com.farmart.entity.Blog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository interface for Blog entity
 * Provides database operations for blog management including search and filtering
 * 
 * @author FarmArt Team
 * @version 1.0.0
 */
@Repository
public interface BlogRepository extends JpaRepository<Blog, Long> {
    
    /**
     * Find blogs by author
     * @param userId The author user ID
     * @return List of blogs by the author
     */
    List<Blog> findByUserId(Long userId);
    
    /**
     * Find blogs by category
     * @param category The blog category
     * @return List of blogs in the specified category
     */
    List<Blog> findByCategory(Blog.BlogCategory category);
    
    /**
     * Find published blogs
     * @return List of published blogs
     */
    List<Blog> findByPublishedTrue();
    
    /**
     * Find paginated published blogs
     * @param pageable The pagination parameters
     * @return Page of published blogs
     */
    Page<Blog> findByPublishedTrue(Pageable pageable);
    
    /**
     * Find published blogs by category
     * @param category The blog category
     * @param published Published status
     * @return List of published blogs in the specified category
     */
    @Query("SELECT b FROM Blog b WHERE b.published = :published AND b.category = :category")
    List<Blog> findByCategoryAndPublished(@Param("category") Blog.BlogCategory category, @Param("published") Boolean published);

    Page<Blog> findByCategoryAndPublished(Blog.BlogCategory category, Boolean published, Pageable pageable);
    
    /**
     * Search blogs by title (case-insensitive)
     * @param title The blog title to search for
     * @return List of blogs matching the title
     */
    @Query("SELECT b FROM Blog b WHERE LOWER(b.title) LIKE LOWER(CONCAT('%', :title, '%'))")
    List<Blog> findByTitleContainingIgnoreCase(@Param("title") String title);
    
    /**
     * Search blogs by title or content (case-insensitive)
     * @param searchTerm The search term
     * @return List of blogs matching the search term
     */
    @Query("SELECT b FROM Blog b WHERE " +
           "LOWER(b.title) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(b.content) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(b.summary) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Blog> findByTitleOrContentContainingIgnoreCase(@Param("searchTerm") String searchTerm);
    
    /**
     * Find blogs by author name (case-insensitive)
     * @param authorName The author name to search for
     * @return List of blogs by the author name
     */
    @Query("SELECT b FROM Blog b WHERE LOWER(b.authorName) LIKE LOWER(CONCAT('%', :authorName, '%'))")
    List<Blog> findByAuthorNameContainingIgnoreCase(@Param("authorName") String authorName);
    
    /**
     * Find recently published blogs
     * @param sinceDate The date to look back from
     * @return List of blogs published since the specified date
     */
    @Query("SELECT b FROM Blog b WHERE b.published = true AND b.publishedAt >= :sinceDate ORDER BY b.publishedAt DESC")
    List<Blog> findRecentlyPublishedBlogs(@Param("sinceDate") LocalDateTime sinceDate);
    
    /**
     * Find popular blogs by view count
     * @return List of blogs sorted by view count (descending)
     */
    @Query("SELECT b FROM Blog b WHERE b.published = true ORDER BY b.viewCount DESC")
    List<Blog> findPopularBlogs();
    
    /**
     * Find latest published blogs
     * @return List of latest published blogs
     */
    @Query("SELECT b FROM Blog b WHERE b.published = true ORDER BY b.publishedAt DESC")
    List<Blog> findLatestPublishedBlogs();
    
    /**
     * Find blogs published within a date range
     * @param startDate Start date
     * @param endDate End date
     * @return List of blogs published within the date range
     */
    @Query("SELECT b FROM Blog b WHERE b.published = true AND b.publishedAt >= :startDate AND b.publishedAt <= :endDate ORDER BY b.publishedAt DESC")
    List<Blog> findBlogsPublishedBetween(@Param("startDate") LocalDateTime startDate, 
                                         @Param("endDate") LocalDateTime endDate);
    
    /**
     * Count blogs by author
     * @param userId Author user ID
     * @return Number of blogs by the author
     */
    @Transactional
    long countByUserId(Long userId);
    
    /**
     * Count blogs by category
     * @param category The blog category
     * @return Number of blogs in the category
     */
    long countByCategory(Blog.BlogCategory category);
    
    /**
     * Count published blogs
     * @return Number of published blogs
     */
    long countByPublishedTrue();
    
    /**
     * Find unpublished blogs (drafts)
     * @return List of unpublished blogs
     */
    List<Blog> findByPublishedFalse();
    
    /**
     * Find blogs by author and published status
     * @param userId The author user ID
     * @param published The published status
     * @return List of blogs by author with specified published status
     */
    List<Blog> findByUserIdAndPublished(Long userId, Boolean published);
}
