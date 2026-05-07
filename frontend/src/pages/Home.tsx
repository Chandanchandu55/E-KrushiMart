import React from 'react';
import { Link } from 'react-router-dom';
import { useAuth } from '../contexts/AuthContext';
import {
  ShoppingBagIcon,
  BookOpenIcon,
  ArrowRightIcon,
  CheckCircleIcon,
} from '@heroicons/react/24/outline';

/**
 * Home page component for FarmArt application
 * Provides landing page with hero section and feature highlights
 * 
 * @author FarmArt Team
 * @version 1.0.0
 */
const Home: React.FC = () => {
  const { isAuthenticated } = useAuth();

  return (
    <div className="min-h-screen">
      {/* Hero Section */}
      <section className="bg-gradient-to-r from-green-600 to-green-800 text-white">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-24">
          <div className="text-center">
            <h1 className="text-4xl md:text-6xl font-bold mb-6">
              Welcome to FarmArt
            </h1>
            <p className="text-xl md:text-2xl mb-8 max-w-3xl mx-auto">
              Your complete e-commerce platform for farmers. Buy agricultural tools, 
              sell your crops, and stay updated with market prices and weather information.
            </p>
            <div className="flex flex-col sm:flex-row gap-4 justify-center">
              {isAuthenticated ? (
                <>
                  <Link
                    to="/dashboard"
                    className="btn-primary text-lg px-8 py-3"
                  >
                    Go to Dashboard
                  </Link>
                  <Link
                    to="/products"
                    className="bg-white text-green-600 hover:bg-gray-100 font-bold py-3 px-8 rounded-lg text-lg transition duration-200"
                  >
                    Browse Products
                  </Link>
                </>
              ) : (
                <>
                  <Link
                    to="/register"
                    className="btn-primary text-lg px-8 py-3"
                  >
                    Get Started
                  </Link>
                  <Link
                    to="/products"
                    className="bg-white text-green-600 hover:bg-gray-100 font-bold py-3 px-8 rounded-lg text-lg transition duration-200"
                  >
                    Browse Products
                  </Link>
                </>
              )}
            </div>
          </div>
        </div>
      </section>

      {/* Features Section */}
      <section className="py-20 bg-white">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="text-center mb-16">
            <h2 className="text-3xl md:text-4xl font-bold text-gray-900 mb-4">
              Why Choose FarmArt?
            </h2>
            <p className="text-xl text-gray-600 max-w-3xl mx-auto">
              We provide everything farmers need to succeed in today's digital marketplace
            </p>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-3 gap-8">
            {/* Buy Products Feature */}
            <div className="text-center p-6">
              <div className="bg-green-100 rounded-full p-4 w-16 h-16 mx-auto mb-4 flex items-center justify-center">
                <ShoppingBagIcon className="h-8 w-8 text-green-600" />
              </div>
              <h3 className="text-xl font-semibold text-gray-900 mb-3">
                Buy Agricultural Products
              </h3>
              <p className="text-gray-600 mb-4">
                Access a wide range of agricultural tools, seeds, fertilizers, and machinery 
                from verified sellers at competitive prices.
              </p>
              <Link
                to="/products"
                className="inline-flex items-center text-green-600 hover:text-green-700 font-medium"
              >
                Shop Now
                <ArrowRightIcon className="ml-2 h-4 w-4" />
              </Link>
            </div>

            {/* Sell Crops Feature */}
            <div className="text-center p-6">
              <div className="bg-green-100 rounded-full p-4 w-16 h-16 mx-auto mb-4 flex items-center justify-center">
                <ShoppingBagIcon className="h-8 w-8 text-green-600" />
              </div>
              <h3 className="text-xl font-semibold text-gray-900 mb-3">
                Sell Your Crops
              </h3>
              <p className="text-gray-600 mb-4">
                List your crops for sale and connect directly with buyers. 
                Set your own prices and manage your inventory easily.
              </p>
              <Link
                to="/crops"
                className="inline-flex items-center text-green-600 hover:text-green-700 font-medium"
              >
                View Crops
                <ArrowRightIcon className="ml-2 h-4 w-4" />
              </Link>
            </div>

            {/* Blog & Information Feature */}
            <div className="text-center p-6">
              <div className="bg-green-100 rounded-full p-4 w-16 h-16 mx-auto mb-4 flex items-center justify-center">
                <BookOpenIcon className="h-8 w-8 text-green-600" />
              </div>
              <h3 className="text-xl font-semibold text-gray-900 mb-3">
                Market & Weather Updates
              </h3>
              <p className="text-gray-600 mb-4">
                Stay informed with the latest market prices, weather forecasts, 
                and farming tips from agricultural experts.
              </p>
              <Link
                to="/blogs"
                className="inline-flex items-center text-green-600 hover:text-green-700 font-medium"
              >
                Read Blogs
                <ArrowRightIcon className="ml-2 h-4 w-4" />
              </Link>
            </div>
          </div>
        </div>
      </section>

      {/* Benefits Section */}
      <section className="py-20 bg-gray-50">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="grid grid-cols-1 lg:grid-cols-2 gap-12 items-center">
            <div>
              <h2 className="text-3xl md:text-4xl font-bold text-gray-900 mb-6">
                Benefits for Farmers
              </h2>
              <div className="space-y-4">
                <div className="flex items-start">
                  <CheckCircleIcon className="h-6 w-6 text-green-600 mt-1 mr-3 flex-shrink-0" />
                  <div>
                    <h3 className="font-semibold text-gray-900">Direct Market Access</h3>
                    <p className="text-gray-600">Connect directly with buyers without intermediaries</p>
                  </div>
                </div>
                <div className="flex items-start">
                  <CheckCircleIcon className="h-6 w-6 text-green-600 mt-1 mr-3 flex-shrink-0" />
                  <div>
                    <h3 className="font-semibold text-gray-900">Fair Pricing</h3>
                    <p className="text-gray-600">Set competitive prices and get better returns</p>
                  </div>
                </div>
                <div className="flex items-start">
                  <CheckCircleIcon className="h-6 w-6 text-green-600 mt-1 mr-3 flex-shrink-0" />
                  <div>
                    <h3 className="font-semibold text-gray-900">Quality Tools</h3>
                    <p className="text-gray-600">Access genuine agricultural products and equipment</p>
                  </div>
                </div>
                <div className="flex items-start">
                  <CheckCircleIcon className="h-6 w-6 text-green-600 mt-1 mr-3 flex-shrink-0" />
                  <div>
                    <h3 className="font-semibold text-gray-900">Expert Guidance</h3>
                    <p className="text-gray-600">Learn from experienced farmers and agricultural experts</p>
                  </div>
                </div>
              </div>
            </div>
            <div className="bg-green-100 rounded-lg p-8">
              <h3 className="text-2xl font-bold text-gray-900 mb-4">
                Ready to Get Started?
              </h3>
              <p className="text-gray-700 mb-6">
                Join thousands of farmers who are already using FarmArt to grow their business 
                and improve their farming practices.
              </p>
              {!isAuthenticated && (
                <Link
                  to="/register"
                  className="btn-primary inline-block"
                >
                  Register Now
                </Link>
              )}
            </div>
          </div>
        </div>
      </section>
    </div>
  );
};

export default Home;
