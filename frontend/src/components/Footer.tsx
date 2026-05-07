import React from 'react';
import { Link } from 'react-router-dom';
import { HomeIcon, EnvelopeIcon, PhoneIcon, MapPinIcon } from '@heroicons/react/24/outline';

/**
 * Footer component for FarmArt application
 * Provides site navigation links and contact information
 * 
 * @author FarmArt Team
 * @version 1.0.0
 */
const Footer: React.FC = () => {
  const currentYear = new Date().getFullYear();

  return (
    <footer className="bg-gray-900 text-white">
      <div className="max-w-7xl mx-auto py-12 px-4 sm:px-6 lg:px-8">
        <div className="grid grid-cols-1 md:grid-cols-4 gap-8">
          {/* Company Info */}
          <div className="col-span-1">
            <div className="flex items-center">
              <HomeIcon className="h-8 w-8 text-green-400" />
              <span className="ml-2 text-3xl font-bold">E-krushiMart</span>
            </div>
            <p className="mt-4 text-gray-300 text-sm">
              Connecting farmers with buyers through our comprehensive e-commerce platform. 
              Buy agricultural tools and sell your crops with ease.
            </p>
          </div>

          {/* Quick Links */}
          <div className="col-span-1">
            <h3 className="text-sm font-semibold text-gray-300 tracking-wider uppercase mb-4">
              Quick Links
            </h3>
            <ul className="space-y-2">
              <li>
                <Link to="/" className="text-gray-300 hover:text-white text-sm">
                  Home
                </Link>
              </li>
              <li>
                <Link to="/products" className="text-gray-300 hover:text-white text-sm">
                  Products
                </Link>
              </li>
              <li>
                <Link to="/crops" className="text-gray-300 hover:text-white text-sm">
                  Crops
                </Link>
              </li>
              <li>
                <Link to="/blogs" className="text-gray-300 hover:text-white text-sm">
                  Blogs
                </Link>
              </li>
            </ul>
          </div>

          {/* Categories */}
          <div className="col-span-1">
            <h3 className="text-sm font-semibold text-gray-300 tracking-wider uppercase mb-4">
              Categories
            </h3>
            <ul className="space-y-2">
              <li>
                <Link to="/products?category=TOOLS" className="text-gray-300 hover:text-white text-sm">
                  Agricultural Tools
                </Link>
              </li>
              <li>
                <Link to="/products?category=SEEDS" className="text-gray-300 hover:text-white text-sm">
                  Seeds & Saplings
                </Link>
              </li>
              <li>
                <Link to="/crops?type=GRAINS" className="text-gray-300 hover:text-white text-sm">
                  Grains & Cereals
                </Link>
              </li>
              <li>
                <Link to="/crops?type=VEGETABLES" className="text-gray-300 hover:text-white text-sm">
                  Vegetables
                </Link>
              </li>
            </ul>
          </div>

          {/* Contact Info */}
          <div className="col-span-1">
            <h3 className="text-sm font-semibold text-gray-300 tracking-wider uppercase mb-4">
              Contact Us
            </h3>
            <ul className="space-y-2">
              <li className="flex items-center text-gray-300 text-sm">
                <EnvelopeIcon className="h-4 w-4 mr-2 text-green-400" />
                support@e-krushimart.com
              </li>
              <li className="flex items-center text-gray-300 text-sm">
                <PhoneIcon className="h-4 w-4 mr-2 text-green-400" />
                +91 99025 67047
              </li>
              <li className="flex items-start text-gray-300 text-sm">
                <MapPinIcon className="h-4 w-4 mr-2 text-green-400 mt-0.5" />
                Agricultural Hub, Bangalore, Karnataka 560001
              </li>
            </ul>
          </div>
        </div>

        {/* Bottom section */}
        <div className="mt-8 pt-8 border-t border-gray-700">
          <div className="flex flex-col md:flex-row justify-between items-center">
            <div className="text-sm text-gray-300">
              © {currentYear} E-krushiMart. All rights reserved.
            </div>
            <div className="mt-4 md:mt-0 flex space-x-6">
              <Link to="/privacy" className="text-gray-300 hover:text-white text-sm">
                Privacy Policy
              </Link>
              <Link to="/terms" className="text-gray-300 hover:text-white text-sm">
                Terms of Service
              </Link>
              <Link to="/about" className="text-gray-300 hover:text-white text-sm">
                About Us
              </Link>
            </div>
          </div>
        </div>
      </div>
    </footer>
  );
};

export default Footer;
