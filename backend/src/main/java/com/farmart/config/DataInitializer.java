package com.farmart.config;

import com.farmart.entity.*;
import com.farmart.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

/**
 * Data initialization class for FarmArt application
 * Creates demo data for development and testing purposes
 * 
 * @author FarmArt Team
 * @version 1.0.0
 */
@Configuration
public class DataInitializer {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CropRepository cropRepository;

    @Autowired
    private BlogRepository blogRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Initialize demo data
     * @return CommandLineRunner bean
     */
    @Bean
    public CommandLineRunner initData() {
        return args -> {
            System.out.println("Initializing demo data...");
            
            // Create demo users
            createDemoUsers();
            
            // Create demo products
            createDemoProducts();
            
            // Create demo crops
            createDemoCrops();
            
            // Create demo blog posts
            createDemoBlogs();
            
            System.out.println("Demo data initialization completed!");
        };
    }

    /**
     * Create demo users
     */
    private void createDemoUsers() {
        // Admin user
        User admin = new User();
        admin.setUsername("admin");
        admin.setEmail("admin@farmart.com");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setFullName("FarmArt Admin");
        admin.setPhoneNumber("+91 98765 43210");
        admin.setAddress("FarmArt HQ, Bangalore");
        admin.setRole(User.UserRole.ADMIN);
        admin.setEnabled(true);
        admin.setCreatedAt(LocalDateTime.now());
        userRepository.save(admin);

        // Farmer user 1
        User farmer1 = new User();
        farmer1.setUsername("farmer1");
        farmer1.setEmail("farmer1@demo.com");
        farmer1.setPassword(passwordEncoder.encode("password123"));
        farmer1.setFullName("Rajesh Kumar");
        farmer1.setPhoneNumber("+91 98765 43211");
        farmer1.setAddress("123 Farm Road, Bangalore");
        farmer1.setRole(User.UserRole.FARMER);
        farmer1.setEnabled(true);
        farmer1.setCreatedAt(LocalDateTime.now());
        userRepository.save(farmer1);

        // Farmer user 2
        User farmer2 = new User();
        farmer2.setUsername("farmer2");
        farmer2.setEmail("farmer2@demo.com");
        farmer2.setPassword(passwordEncoder.encode("password123"));
        farmer2.setFullName("Priya Sharma");
        farmer2.setPhoneNumber("+91 98765 43212");
        farmer2.setAddress("456 Village Lane, Mysore");
        farmer2.setRole(User.UserRole.FARMER);
        farmer2.setEnabled(true);
        farmer2.setCreatedAt(LocalDateTime.now());
        userRepository.save(farmer2);

        // Farmer user 3
        User farmer3 = new User();
        farmer3.setUsername("farmer3");
        farmer3.setEmail("farmer3@demo.com");
        farmer3.setPassword(passwordEncoder.encode("password123"));
        farmer3.setFullName("Vijay Reddy");
        farmer3.setPhoneNumber("+91 98765 43215");
        farmer3.setAddress("789 Farming Area, Hyderabad");
        farmer3.setRole(User.UserRole.FARMER);
        farmer3.setEnabled(true);
        farmer3.setCreatedAt(LocalDateTime.now());
        userRepository.save(farmer3);

        // Farmer user 4
        User farmer4 = new User();
        farmer4.setUsername("farmer4");
        farmer4.setEmail("farmer4@demo.com");
        farmer4.setPassword(passwordEncoder.encode("password123"));
        farmer4.setFullName("Lakshmi Devi");
        farmer4.setPhoneNumber("+91 98765 43216");
        farmer4.setAddress("234 Green Valley, Pune");
        farmer4.setRole(User.UserRole.FARMER);
        farmer4.setEnabled(true);
        farmer4.setCreatedAt(LocalDateTime.now());
        userRepository.save(farmer4);

        // Buyer user 1
        User buyer1 = new User();
        buyer1.setUsername("buyer1");
        buyer1.setEmail("buyer1@demo.com");
        buyer1.setPassword(passwordEncoder.encode("password123"));
        buyer1.setFullName("Amit Singh");
        buyer1.setPhoneNumber("+91 98765 43213");
        buyer1.setAddress("789 Market Street, Bangalore");
        buyer1.setRole(User.UserRole.BUYER);
        buyer1.setEnabled(true);
        buyer1.setCreatedAt(LocalDateTime.now());
        userRepository.save(buyer1);

        // Buyer user 2
        User buyer2 = new User();
        buyer2.setUsername("buyer2");
        buyer2.setEmail("buyer2@demo.com");
        buyer2.setPassword(passwordEncoder.encode("password123"));
        buyer2.setFullName("Sneha Patel");
        buyer2.setPhoneNumber("+91 98765 43214");
        buyer2.setAddress("321 Shop Avenue, Hubli");
        buyer2.setRole(User.UserRole.BUYER);
        buyer2.setEnabled(true);
        buyer2.setCreatedAt(LocalDateTime.now());
        userRepository.save(buyer2);

        // Buyer user 3
        User buyer3 = new User();
        buyer3.setUsername("buyer3");
        buyer3.setEmail("buyer3@demo.com");
        buyer3.setPassword(passwordEncoder.encode("password123"));
        buyer3.setFullName("Rakesh Nair");
        buyer3.setPhoneNumber("+91 98765 43217");
        buyer3.setAddress("567 Business Hub, Bangalore");
        buyer3.setRole(User.UserRole.BUYER);
        buyer3.setEnabled(true);
        buyer3.setCreatedAt(LocalDateTime.now());
        userRepository.save(buyer3);

        System.out.println("Created demo users: admin, 4 farmers, 3 buyers");
    }

    /**
     * Create demo products
     */
    private void createDemoProducts() {
        List<Product> products = Arrays.asList(
            createProduct("Organic Fertilizers", "High-quality organic fertilizer for crops", 
                new BigDecimal("1500.00"), Product.ProductCategory.FERTILIZERS, "farmer1"),
            createProduct("Pesticides", "Effective pest control solution", 
                new BigDecimal("800.00"), Product.ProductCategory.PESTICIDES, "farmer1"),
            createProduct("Farm Tools Set", "Complete set of farming tools", 
                new BigDecimal("5000.00"), Product.ProductCategory.TOOLS, "farmer1"),
            createProduct("Seeds Package", "Premium quality seeds for vegetables", 
                new BigDecimal("300.00"), Product.ProductCategory.SEEDS, "farmer2"),
            createProduct("Irrigation System", "Modern drip irrigation setup", 
                new BigDecimal("12000.00"), Product.ProductCategory.IRRIGATION, "farmer2"),
            createProduct("Wheat Grain Bags", "High quality wheat grain in bags", 
                new BigDecimal("500.00"), Product.ProductCategory.SEEDS, "farmer3"),
            createProduct("Farm Machinery Parts", "Essential machinery parts for farms", 
                new BigDecimal("2000.00"), Product.ProductCategory.MACHINERY, "farmer3"),
            createProduct("Greenhouse Supplies", "Complete greenhouse setup supplies", 
                new BigDecimal("3000.00"), Product.ProductCategory.GREENHOUSE, "farmer4"),
            createProduct("Packaging Materials", "Agricultural product packaging", 
                new BigDecimal("150.00"), Product.ProductCategory.PACKAGING, "farmer4"),
            createProduct("Livestock Feed", "Premium livestock feed and supplements", 
                new BigDecimal("800.00"), Product.ProductCategory.LIVESTOCK, "farmer1")
        );

        productRepository.saveAll(products);
        System.out.println("Created demo products: " + products.size() + " items");
    }

    /**
     * Helper method to create product
     */
    private Product createProduct(String name, String description, BigDecimal price, 
                                  Product.ProductCategory category, String sellerUsername) {
        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setCategory(category);
        product.setStockQuantity(100);
        product.setImageUrl(getProductImageUrl(category));
        product.setSeller(userRepository.findByUsername(sellerUsername).orElse(null));
        product.setCreatedAt(LocalDateTime.now());
        return product;
    }

    /**
     * Get image URL based on product category
     */
    private String getProductImageUrl(Product.ProductCategory category) {
        return switch (category) {
            case FERTILIZERS -> "https://images.unsplash.com/photo-1586771107445-d3ca888129ff?w=400";
            case PESTICIDES -> "https://images.unsplash.com/photo-1591370874668-7a4a4c5c5f38?w=400";
            case TOOLS -> "https://images.unsplash.com/photo-1416879595882-3373a0480b5b?w=400";
            case SEEDS -> "https://images.unsplash.com/photo-1464226184884-fa280b87c399?w=400";
            case IRRIGATION -> "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=400";
            case MACHINERY -> "https://images.unsplash.com/photo-1592982537447-7440770cbfc9?w=400";
            case GREENHOUSE -> "https://images.unsplash.com/photo-1530836369250-ef72a3f5cda8?w=400";
            case PACKAGING -> "https://images.unsplash.com/photo-1586528116311-ad8dd3c8310d?w=400";
            case LIVESTOCK -> "https://images.unsplash.com/photo-1500595046743-cd271d694d30?w=400";
            case OTHERS -> "https://images.unsplash.com/photo-1500382017468-9049fed747ef?w=400";
        };
    }

    /**
     * Create demo crops
     */
    private void createDemoCrops() {
        List<Crop> crops = Arrays.asList(
            createCrop("Tomato Seeds", "Fresh organic tomato seeds", 
                new BigDecimal("150.00"), Crop.CropType.VEGETABLES, "farmer1", 500),
            createCrop("Wheat Grains", "High quality wheat grains", 
                new BigDecimal("25.00"), Crop.CropType.GRAINS, "farmer2", 1000),
            createCrop("Rice Seeds", "Premium rice seeds for farming", 
                new BigDecimal("250.00"), Crop.CropType.GRAINS, "farmer2", 800),
            createCrop("Carrot Seeds", "Orange and crunchy carrot seeds", 
                new BigDecimal("120.00"), Crop.CropType.VEGETABLES, "farmer3", 600),
            createCrop("Apple Fruits", "Sweet organic apples", 
                new BigDecimal("80.00"), Crop.CropType.FRUITS, "farmer3", 400),
            createCrop("Lentils", "High protein lentils", 
                new BigDecimal("320.00"), Crop.CropType.PULSES, "farmer4", 300),
            createCrop("Turmeric", "Organic turmeric rhizomes", 
                new BigDecimal("1200.00"), Crop.CropType.SPICES, "farmer4", 150),
            createCrop("Cotton Seeds", "Bt cotton seeds with pest resistance", 
                new BigDecimal("450.00"), Crop.CropType.FIBER, "farmer1", 250),
            createCrop("Sugarcane", "High quality sugarcane for crushing", 
                new BigDecimal("800.00"), Crop.CropType.SUGARCANE, "farmer2", 100),
            createCrop("Sunflower Seeds", "Oilseed sunflower variety", 
                new BigDecimal("180.00"), Crop.CropType.OILSEEDS, "farmer3", 350)
        );

        cropRepository.saveAll(crops);
        System.out.println("Created demo crops: " + crops.size() + " items");
    }

    /**
     * Helper method to create crop
     */
    private Crop createCrop(String name, String description, BigDecimal price, 
                           Crop.CropType cropType, String sellerUsername, int availableQuantity) {
        Crop crop = new Crop();
        crop.setCropName(name);
        crop.setDescription(description);
        crop.setPricePerUnit(price);
        crop.setUnitType(Crop.UnitType.KILOGRAM);
        crop.setAvailableQuantity(new BigDecimal(availableQuantity));
        crop.setCropType(cropType);
        crop.setHarvestDate(LocalDateTime.now().minusDays(30));
        crop.setImageUrl("https://images.unsplash.com/photo-1500382017468-9049fed747ef?w=400");
        crop.setSeller(userRepository.findByUsername(sellerUsername).orElse(null));
        crop.setCreatedAt(LocalDateTime.now());
        return crop;
    }

    /**
     * Create demo blog posts
     */
    private void createDemoBlogs() {
        // Get admin user for blogs
        User admin = userRepository.findByUsername("farmer1").orElse(null);
        
        List<Blog> blogs = Arrays.asList(
            createBlog("Best Practices for Organic Farming", 
                     "Learn about the latest organic farming techniques and how to implement them on your farm.",
                     Blog.BlogCategory.FARMING_TIPS, admin),
            createBlog("Understanding Crop Rotation", 
                     "Crop rotation is essential for maintaining soil health and maximizing yields.",
                     Blog.BlogCategory.FARMING_TIPS, admin),
            createBlog("Weather Patterns and Farming", 
                     "Understanding weather patterns can help you make better farming decisions.",
                     Blog.BlogCategory.WEATHER, admin),
            createBlog("Market Prices This Week", 
                     "Analysis of current market prices for various agricultural products.",
                     Blog.BlogCategory.MARKET_PRICE, admin),
            createBlog("Sustainable Agriculture Guide", 
                     "Discover sustainable farming practices that benefit both the environment and your profitability.",
                     Blog.BlogCategory.FARMING_TIPS, admin),
            createBlog("Modern Farming Technology", 
                     "How IoT and AI are transforming modern agriculture.",
                     Blog.BlogCategory.TECHNOLOGY, admin),
            createBlog("Success Stories from Farmers", 
                     "Inspiring success stories from farmers who increased their yield significantly.",
                     Blog.BlogCategory.SUCCESS_STORIES, admin),
            createBlog("Government Agricultural Policies", 
                     "New government policies affecting farmers in 2026.",
                     Blog.BlogCategory.POLICY, admin),
            createBlog("Organic Certification Process", 
                     "Complete guide to getting your farm certified as organic.",
                     Blog.BlogCategory.CROP_INFO, admin),
            createBlog("Pest Management Without Chemicals", 
                     "Natural and organic methods for managing crop pests.",
                     Blog.BlogCategory.FARMING_TIPS, admin)
        );

        blogRepository.saveAll(blogs);
        System.out.println("Created demo blog posts: " + blogs.size() + " articles");
    }

    /**
     * Helper method to create blog
     */
    private Blog createBlog(String title, String content, Blog.BlogCategory category, User author) {
        Blog blog = new Blog();
        blog.setTitle(title);
        blog.setContent(content);
        blog.setCategory(category);
        blog.setPublished(true);
        blog.setUser(author);
        blog.setAuthorName(author != null ? author.getFullName() : "FarmArt Team");
        blog.setFeaturedImage("https://images.unsplash.com/photo-1500382017468-9049fed747ef?w=400");
        blog.setViewCount(0L);
        blog.setCreatedAt(LocalDateTime.now());
        blog.setUpdatedAt(LocalDateTime.now());
        return blog;
    }
}
