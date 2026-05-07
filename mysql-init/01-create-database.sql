-- FarmArt Database Initialization Script
-- This script creates the initial database structure and sample data
-- for the FarmArt e-commerce platform

-- Create database if not exists (handled by Docker environment)
-- CREATE DATABASE IF NOT EXISTS farmart;
-- USE farmart;

-- Insert sample categories and initial data
-- This would be populated by JPA/Hibernate automatically

-- Sample users for testing (passwords are hashed)
-- Note: These are just examples - actual users should register through the application

-- Sample admin user
INSERT INTO users (username, email, password, full_name, phone_number, address, role, enabled, created_at) VALUES
('admin', 'admin@farmart.com', '$2a$10$N.zmdr9k7uOCQb9rqMguO9HPJ0M8b9xVZzL1xV9yO9Y6zL5qO', 'FarmArt Admin', '+91 98765 43210', 'FarmArt HQ, Bangalore', 'ADMIN', true, NOW())
ON DUPLICATE KEY UPDATE id = id;

-- Sample farmer user
INSERT INTO users (username, email, password, full_name, phone_number, address, role, enabled, created_at) VALUES
('farmer', 'farmer@demo.com', '$2a$10$N.zmdr9k7uOCQb9rqMguO9HPJ0M8b9xVZzL1xV9yO9Y6zL5qO', 'Demo Farmer', '+91 98765 43211', '123 Farm Road, Bangalore', 'FARMER', true, NOW())
ON DUPLICATE KEY UPDATE id = id;

-- Sample buyer user
INSERT INTO users (username, email, password, full_name, phone_number, address, role, enabled, created_at) VALUES
('buyer', 'buyer@demo.com', '$2a$10$N.zmdr9k7uOCQb9rqMguO9HPJ0M8b9xVZzL1xV9yO9Y6zL5qO', 'Demo Buyer', '+91 98765 43212', '456 Market Street, Bangalore', 'BUYER', true, NOW())
ON DUPLICATE KEY UPDATE id = id;

-- Note: The password hash above corresponds to 'password123'
-- In production, users should register through the application interface
