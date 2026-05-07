package com.farmart.service;

import com.farmart.entity.Blog;
import com.farmart.repository.BlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Blog Service class for FarmArt application
 * Provides business logic for blog management operations
 * 
 * @author FarmArt Team
 * @version 1.0.0
 */
@Service
@Transactional
public class BlogService {

    @Autowired
    private BlogRepository blogRepository;

    /**
     * Create a new blog
     * @param blog Blog object to create
     * @return Created blog object
     */
    public Blog createBlog(@NonNull Blog blog) {
        return blogRepository.save(blog);
    }

    /**
     * Get blog by ID
     * @param id Blog ID
     * @return Optional containing blog if found
     */
    @Transactional
    public Optional<Blog> getBlogById(@NonNull Long id) {
        return blogRepository.findById(id);
    }

    /**
     * Update blog information
     * @param id Blog ID
     * @param blogDetails Updated blog details
     * @return Updated blog object
     */
    public Blog updateBlog(@NonNull Long id, @NonNull Blog blogDetails) {
        Blog blog = blogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Blog not found with id: " + id));
        
        // Update blog details
        blog.setTitle(blogDetails.getTitle());
        blog.setContent(blogDetails.getContent());
        blog.setSummary(blogDetails.getSummary());
        blog.setFeaturedImage(blogDetails.getFeaturedImage());
        blog.setCategory(blogDetails.getCategory());
        blog.setPublished(blogDetails.getPublished());
        
        return blogRepository.save(blog);
    }

    /**
     * Delete blog
     * @param id Blog ID
     */
    public void deleteBlog(@NonNull Long id) {
        Blog blog = blogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Blog not found with id: " + id));
        
        blogRepository.delete(blog);
    }

    /**
     * Get all blogs
     * @return List of all blogs
     */
    @Transactional
    public List<Blog> getAllBlogs() {
        return blogRepository.findAll();
    }

    /**
     * Get published blogs
     * @return List of published blogs
     */
    @Transactional
    public List<Blog> getPublishedBlogs() {
        return blogRepository.findByPublishedTrue();
    }

    /**
     * Get blogs by author
     * @param userId Author user ID
     * @return List of blogs by the author
     */
    @Transactional
    public List<Blog> getBlogsByAuthor(Long userId) {
        return blogRepository.findByUserId(userId);
    }

    /**
     * Get published blogs by author
     * @param userId Author user ID
     * @return List of published blogs by the author
     */
    @Transactional
    public List<Blog> getPublishedBlogsByAuthor(Long userId) {
        return blogRepository.findByUserIdAndPublished(userId, true);
    }

    /**
     * Get blogs by category
     * @param category Blog category
     * @return List of blogs in the specified category
     */
    @Transactional
    public List<Blog> getBlogsByCategory(Blog.BlogCategory category) {
        return blogRepository.findByCategory(category);
    }

    /**
     * Get published blogs by category
     * @param category Blog category
     * @return List of published blogs in the specified category
     */
    @Transactional
    public List<Blog> getPublishedBlogsByCategory(Blog.BlogCategory category) {
        return blogRepository.findByCategoryAndPublished(category, true);
    }

    /**
     * Search blogs by title
     * @param title Blog title to search for
     * @return List of blogs matching the title
     */
    @Transactional
    public List<Blog> searchBlogsByTitle(String title) {
        return blogRepository.findByTitleContainingIgnoreCase(title);
    }

    /**
     * Search blogs by title or content
     * @param searchTerm Search term
     * @return List of blogs matching the search term
     */
    @Transactional
    public List<Blog> searchBlogs(String searchTerm) {
        return blogRepository.findByTitleOrContentContainingIgnoreCase(searchTerm);
    }

    /**
     * Get blogs by author name
     * @param authorName Author name to search for
     * @return List of blogs by the author name
     */
    @Transactional
    public List<Blog> getBlogsByAuthorName(String authorName) {
        return blogRepository.findByAuthorNameContainingIgnoreCase(authorName);
    }

    /**
     * Get recently published blogs
     * @param days Number of days to look back
     * @return List of recently published blogs
     */
    @Transactional
    public List<Blog> getRecentlyPublishedBlogs(int days) {
        LocalDateTime sinceDate = LocalDateTime.now().minusDays(days);
        return blogRepository.findRecentlyPublishedBlogs(sinceDate);
    }

    /**
     * Get popular blogs (by view count)
     * @return List of popular blogs
     */
    @Transactional
    public List<Blog> getPopularBlogs() {
        return blogRepository.findPopularBlogs();
    }

    /**
     * Get latest published blogs
     * @return List of latest published blogs
     */
    @Transactional
    public List<Blog> getLatestPublishedBlogs() {
        return blogRepository.findLatestPublishedBlogs();
    }

    /**
     * Get blogs published within a date range
     * @param startDate Start date
     * @param endDate End date
     * @return List of blogs published within the date range
     */
    @Transactional
    public List<Blog> getBlogsPublishedBetween(LocalDateTime startDate, LocalDateTime endDate) {
        return blogRepository.findBlogsPublishedBetween(startDate, endDate);
    }

    /**
     * Increment blog view count
     * @param id Blog ID
     */
    public void incrementViewCount(Long id) {
        Blog blog = blogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Blog not found with id: " + id));
        
        blog.incrementViewCount();
        blogRepository.save(blog);
    }

    /**
     * Publish blog
     * @param id Blog ID
     */
    public void publishBlog(Long id) {
        Blog blog = blogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Blog not found with id: " + id));
        
        blog.setPublished(true);
        blogRepository.save(blog);
    }

    /**
     * Unpublish blog (set to draft)
     * @param id Blog ID
     */
    public void unpublishBlog(Long id) {
        Blog blog = blogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Blog not found with id: " + id));
        
        blog.setPublished(false);
        blogRepository.save(blog);
    }

    /**
     * Get unpublished blogs (drafts)
     * @return List of unpublished blogs
     */
    @Transactional
    public List<Blog> getDraftBlogs() {
        return blogRepository.findByPublishedFalse();
    }

    /**
     * Count blogs by author
     * @param userId Author user ID
     * @return Number of blogs by the author
     */
    @Transactional
    public long countBlogsByAuthor(Long userId) {
        return blogRepository.countByUserId(userId);
    }

    /**
     * Count blogs by category
     * @param category Blog category
     * @return Number of blogs in the category
     */
    @Transactional
    public long countBlogsByCategory(Blog.BlogCategory category) {
        return blogRepository.countByCategory(category);
    }

    /**
     * Count published blogs
     * @return Number of published blogs
     */
    @Transactional
    public long countPublishedBlogs() {
        return blogRepository.countByPublishedTrue();
    }

    /**
     * Get paginated blogs
     * @param pageable Pageable object
     * @return Page of blogs
     */
    @Transactional
    public Page<Blog> getPagedBlogs(@NonNull Pageable pageable) {
        return blogRepository.findAll(pageable);
    }

    /**
     * Get paginated published blogs
     * @param pageable Pageable object
     * @return Page of published blogs
     */
    @Transactional
    public Page<Blog> getPagedPublishedBlogs(@NonNull Pageable pageable) {
        return blogRepository.findByPublishedTrue(pageable);
    }

    /**
     * Get paginated published blogs by category
     * @param category Blog category
     * @param pageable Pageable object
     * @return Page of published blogs in the specified category
     */
    @Transactional
    public Page<Blog> getPaginatedPublishedBlogsByCategory(Blog.BlogCategory category, Pageable pageable) {
        return blogRepository.findByCategoryAndPublished(category, true, pageable);
    }
}
