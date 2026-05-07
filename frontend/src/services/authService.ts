import axios from 'axios';

/**
 * Type definitions for authentication service
 */
interface LoginResponse {
  token: string;
  type: string;
  id: number;
  username: string;
  email: string;
  fullName: string;
  role: 'FARMER' | 'BUYER' | 'ADMIN';
}

interface RegisterResponse extends LoginResponse {}

interface RegisterData {
  username: string;
  email: string;
  password: string;
  fullName: string;
  phoneNumber?: string;
  address?: string;
  role?: 'FARMER' | 'BUYER';
}

interface User {
  id: number;
  username: string;
  email: string;
  fullName: string;
  phoneNumber?: string;
  address?: string;
  role: 'FARMER' | 'BUYER' | 'ADMIN';
  enabled: boolean;
  createdAt: string;
}

interface TokenValidationResponse {
  valid: boolean;
  username?: string;
  authorities?: Array<{ authority: string }>;
}

/**
 * Authentication service for FarmArt application
 * Handles all authentication-related API calls
 * 
 * @author FarmArt Team
 * @version 1.0.0
 */
const API_BASE_URL = 'http://localhost:8080/api';

// Configure axios defaults
axios.defaults.baseURL = API_BASE_URL;

// Add request interceptor to include auth token
axios.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

// Add response interceptor to handle auth errors
axios.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      localStorage.removeItem('token');
      window.location.href = '/login';
    }
    return Promise.reject(error);
  }
);

/**
 * Authentication service object with all auth methods
 */
export const authService = {
  /**
   * Login user with username/email and password
   * @param usernameOrEmail Username or email
   * @param password User password
   * @returns Promise with login response
   */
  async login(usernameOrEmail: string, password: string): Promise<LoginResponse> {
    const response = await axios.post('/auth/login', {
      usernameOrEmail,
      password,
    });
    return response.data;
  },

  /**
   * Register new user
   * @param userData User registration data
   * @returns Promise with registration response
   */
  async register(userData: RegisterData): Promise<RegisterResponse> {
    const response = await axios.post('/auth/register', userData);
    return response.data;
  },

  /**
   * Validate current JWT token
   * @returns Promise with validation response
   */
  async validateToken(): Promise<TokenValidationResponse> {
    const response = await axios.get('/auth/validate');
    return response.data;
  },

  /**
   * Get current user details
   * @returns Promise with user data
   */
  async getCurrentUser(): Promise<User> {
    const response = await axios.get('/auth/me');
    return response.data;
  },

  /**
   * Logout user (clear local storage)
   */
  logout(): void {
    localStorage.removeItem('token');
  },

  /**
   * Check if user is authenticated
   * @returns Boolean indicating authentication status
   */
  isAuthenticated(): boolean {
    return !!localStorage.getItem('token');
  },

  /**
   * Get stored token
   * @returns JWT token or null
   */
  getToken(): string | null {
    return localStorage.getItem('token');
  },

  /**
   * Get user role from token (if available)
   * @returns User role or null
   */
  getUserRole(): string | null {
    const token = localStorage.getItem('token');
    if (!token) return null;
    
    try {
      const payload = JSON.parse(atob(token.split('.')[1]));
      return payload.role || null;
    } catch {
      return null;
    }
  },

  /**
   * Check if user has specific role
   * @param role Role to check
   * @returns Boolean indicating if user has role
   */
  hasRole(role: string): boolean {
    const userRole = this.getUserRole();
    return userRole === role || userRole === 'ADMIN';
  },

  /**
   * Check if user is admin
   * @returns Boolean indicating if user is admin
   */
  isAdmin(): boolean {
    return this.getUserRole() === 'ADMIN';
  },

  /**
   * Check if user is farmer
   * @returns Boolean indicating if user is farmer
   */
  isFarmer(): boolean {
    return this.hasRole('FARMER');
  },

  /**
   * Check if user is buyer
   * @returns Boolean indicating if user is buyer
   */
  isBuyer(): boolean {
    return this.hasRole('BUYER');
  },
};
