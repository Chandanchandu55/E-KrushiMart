package com.farmart.controller;

import com.farmart.entity.Blog;
import com.farmart.service.BlogService;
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
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Blog Controller for FarmArt application
 * Handles blog management operations including CRUD, search, and filtering
 * 
 * @author FarmArt Team
 * @version 1.0.0
 */
@RestController
@RequestMapping("/blogs")
@CrossOrigin(origins = "*", maxAge = 3600)
public class BlogController {

    @Autowired
    private BlogService blogService;

    /**
     * Get all blogs (paginated)
     * @param page Page number (default: 0)
     * @param size Page size (default: 10)
     * @param sort Sort field (default: publishedAt)
     * @param direction Sort direction (default: desc)
     * @return Paginated list of blogs
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllBlogs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "publishedAt") String sort,
            @RequestParam(defaultValue = "desc") String direction) {
        
        try {
            Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? 
                Sort.Direction.DESC : Sort.Direction.ASC;
            Sort sortObj = Sort.by(new Sort.Order(sortDirection, sort));
            Pageable pageable = PageRequest.of(page, size, sortObj);
            
            Page<Blog> blogs = blogService.getPagedBlogs(pageable);
            
            Map<String, Object> response = new HashMap<>();
            response.put("blogs", blogs.getContent());
            response.put("currentPage", blogs.getNumber());
            response.put("totalItems", blogs.getTotalElements());
            response.put("totalPages", blogs.getTotalPages());
            response.put("pageSize", blogs.getSize());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error retrieving blogs: " + e.getMessage()));
        }
    }

    /**
     * Get all published blogs (public endpoint)
     * @param page Page number (default: 0)
     * @param size Page size (default: 10)
     * @param sort Sort field (default: publishedAt)
     * @param direction Sort direction (default: desc)
     * @return Paginated list of published blogs
     */
    @GetMapping("/public")
    public ResponseEntity<Map<String, Object>> getPublishedBlogs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "publishedAt") String sort,
            @RequestParam(defaultValue = "desc") String direction) {
        
        try {
            Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? 
                Sort.Direction.DESC : Sort.Direction.ASC;
            Sort sortObj = Sort.by(new Sort.Order(sortDirection, sort));
            Pageable pageable = PageRequest.of(page, size, sortObj);
            
            Page<Blog> blogs = blogService.getPagedPublishedBlogs(pageable);
            
            Map<String, Object> response = new HashMap<>();
            response.put("blogs", blogs.getContent());
            response.put("currentPage", blogs.getNumber());
            response.put("totalItems", blogs.getTotalElements());
            response.put("totalPages", blogs.getTotalPages());
            response.put("pageSize", blogs.getSize());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error retrieving blogs: " + e.getMessage()));
        }
    }

    /**
     * Get blog by ID
     * @param id Blog ID
     * @return Blog details
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getBlogById(@PathVariable Long id) {
        try {
            Optional<Blog> blog = blogService.getBlogById(id);
            
            if (blog.isPresent()) {
                // Increment view count
                blogService.incrementViewCount(id);
                return ResponseEntity.ok(blog.get());
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error retrieving blog: " + e.getMessage()));
        }
    }

    /**
     * Create new blog
     * @param blog Blog details
     * @return Created blog
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('FARMER', 'ADMIN')")
    public ResponseEntity<?> createBlog(@Valid @RequestBody Blog blog) {
        try {
            Blog newBlog = blogService.createBlog(blog);
            return ResponseEntity.status(HttpStatus.CREATED).body(newBlog);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(createErrorResponse("Error creating blog: " + e.getMessage()));
        }
    }

    /**
     * Update blog (Author or Admin only)
     * @param id Blog ID
     * @param blogDetails Updated blog details
     * @return Updated blog
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('FARMER', 'ADMIN')")
    public ResponseEntity<?> updateBlog(@PathVariable Long id, @Valid @RequestBody Blog blogDetails) {
        try {
            Blog updatedBlog = blogService.updateBlog(id, blogDetails);
            return ResponseEntity.ok(updatedBlog);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(createErrorResponse("Error updating blog: " + e.getMessage()));
        }
    }

    /**
     * Delete blog (Author or Admin only)
     * @param id Blog ID
     * @return Success message
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('FARMER', 'ADMIN')")
    public ResponseEntity<?> deleteBlog(@PathVariable Long id) {
        try {
            blogService.deleteBlog(id);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Blog deleted successfully");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(createErrorResponse("Error deleting blog: " + e.getMessage()));
        }
    }

    /**
     * Search blogs by title or content
     * @param searchTerm Search term
     * @return Search results
     */
    @GetMapping("/search")
    public ResponseEntity<?> searchBlogs(@RequestParam String searchTerm) {
        try {
            List<Blog> blogs = blogService.searchBlogs(searchTerm);
            
            Map<String, Object> response = new HashMap<>();
            response.put("blogs", blogs);
            response.put("searchTerm", searchTerm);
            response.put("count", blogs.size());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error searching blogs: " + e.getMessage()));
        }
    }

    /**
     * Get blogs by category
     * @param category Blog category
     * @param page Page number (default: 0)
     * @param size Page size (default: 10)
     * @return List of blogs in specified category
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<?> getBlogsByCategory(
            @PathVariable Blog.BlogCategory category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        try {
            Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "publishedAt"));
            Page<Blog> blogs = blogService.getPaginatedPublishedBlogsByCategory(category, pageable);
            
            Map<String, Object> response = new HashMap<>();
            response.put("blogs", blogs.getContent());
            response.put("currentPage", blogs.getNumber());
            response.put("totalItems", blogs.getTotalElements());
            response.put("totalPages", blogs.getTotalPages());
            response.put("pageSize", blogs.getSize());
            response.put("category", category);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error retrieving blogs by category: " + e.getMessage()));
        }
    }

    /**
     * Get blogs by author
     * @param authorName Author name
     * @return List of blogs by author
     */
    @GetMapping("/author/{authorName}")
    public ResponseEntity<?> getBlogsByAuthor(@PathVariable String authorName) {
        try {
            List<Blog> blogs = blogService.getBlogsByAuthorName(authorName);
            return ResponseEntity.ok(blogs);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error retrieving blogs by author: " + e.getMessage()));
        }
    }

    /**
     * Get popular blogs (by view count)
     * @return List of popular blogs
     */
    @GetMapping("/popular")
    public ResponseEntity<?> getPopularBlogs() {
        try {
            List<Blog> blogs = blogService.getPopularBlogs();
            return ResponseEntity.ok(blogs);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error retrieving popular blogs: " + e.getMessage()));
        }
    }

    /**
     * Get latest blogs
     * @return List of latest published blogs
     */
    @GetMapping("/latest")
    public ResponseEntity<?> getLatestBlogs() {
        try {
            List<Blog> blogs = blogService.getLatestPublishedBlogs();
            return ResponseEntity.ok(blogs);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error retrieving latest blogs: " + e.getMessage()));
        }
    }

    /**
     * Get recently published blogs
     * @param days Number of days to look back (default: 7)
     * @return List of recently published blogs
     */
    @GetMapping("/recent")
    public ResponseEntity<?> getRecentlyPublishedBlogs(
            @RequestParam(defaultValue = "7") int days) {
        
        try {
            List<Blog> blogs = blogService.getRecentlyPublishedBlogs(days);
            return ResponseEntity.ok(blogs);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error retrieving recently published blogs: " + e.getMessage()));
        }
    }

    /**
     * Publish blog (Author or Admin only)
     * @param id Blog ID
     * @return Success message
     */
    @PostMapping("/{id}/publish")
    @PreAuthorize("hasAnyRole('FARMER', 'ADMIN')")
    public ResponseEntity<?> publishBlog(@PathVariable Long id) {
        try {
            blogService.publishBlog(id);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Blog published successfully");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(createErrorResponse("Error publishing blog: " + e.getMessage()));
        }
    }

    /**
     * Unpublish blog (Author or Admin only)
     * @param id Blog ID
     * @return Success message
     */
    @PostMapping("/{id}/unpublish")
    @PreAuthorize("hasAnyRole('FARMER', 'ADMIN')")
    public ResponseEntity<?> unpublishBlog(@PathVariable Long id) {
        try {
            blogService.unpublishBlog(id);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Blog unpublished successfully");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(createErrorResponse("Error unpublishing blog: " + e.getMessage()));
        }
    }

    /**
     * Helper method to create error response
     */
    private Map<String, Object> createErrorResponse(String message) {
        Map<String, Object> error = new HashMap<>();
        error.put("error", true);
        error.put("message", message);
        return error;
    }
}
