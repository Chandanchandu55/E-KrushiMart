package com.farmart;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application class for FarmArt E-commerce Platform
 * This is the entry point of the Spring Boot application
 * 
 * @author FarmArt Team
 * @version 1.0.0
 * @since 2024
 */
@SpringBootApplication
public class FarmArtApplication {

    /**
     * Main method that starts the Spring Boot application
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(FarmArtApplication.class, args);
    }
}
