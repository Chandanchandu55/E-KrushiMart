import React, { useState } from 'react';
import { Link, useNavigate, useLocation } from 'react-router-dom';
import { useAuth } from '../contexts/AuthContext';
import {
  HomeIcon,
  ShoppingBagIcon,
  BookOpenIcon,
  UserIcon,
  ArrowRightOnRectangleIcon,
  Bars3Icon,
  XMarkIcon,
} from '@heroicons/react/24/outline';

/**
 * Navbar component for FarmArt application
 * Provides navigation menu and user authentication controls
 * 
 * @author FarmArt Team
 * @version 1.0.0
 */
const Navbar: React.FC = () => {
  const { user, isAuthenticated, logout } = useAuth();
  const navigate = useNavigate();
  const location = useLocation();
  const [isMenuOpen, setIsMenuOpen] = useState(false);

  /**
   * Handle logout action
   */
  const handleLogout = () => {
    logout();
    navigate('/');
    setIsMenuOpen(false);
  };

  /**
   * Check if current route matches the given path
   */
  const isActiveRoute = (path: string): boolean => {
    return location.pathname === path;
  };

  /**
   * Navigation links for all users
   */
  const publicLinks = [
    { name: 'Home', path: '/', icon: HomeIcon },
    { name: 'Products', path: '/products', icon: ShoppingBagIcon },
    { name: 'Crops', path: '/crops', icon: BookOpenIcon },
    { name: 'Blogs', path: '/blogs', icon: BookOpenIcon },
  ];

  /**
   * Navigation links for authenticated users
   */
  const privateLinks = [
    { name: 'Dashboard', path: '/dashboard', icon: HomeIcon },
  ];

  return (
    <nav className="bg-white shadow-lg sticky top-0 z-50">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div className="flex justify-between h-16">
          {/* Logo and main navigation */}
          <div className="flex items-center">
            {/* Logo */}
            <Link to="/" className="flex-shrink-0 flex items-center">
              <HomeIcon className="h-5 w-5 text-green-500" />
              <span className="ml-2 text-3xl font-bold text-gray-900">E-krushiMart</span>
            </Link>

            {/* Desktop navigation */}
            <div className="hidden md:block ml-10">
              <div className="flex items-baseline space-x-4">
                {publicLinks.map((link) => {
                  const Icon = link.icon;
                  return (
                    <Link
                      key={link.name}
                      to={link.path}
                      className={`${
                        isActiveRoute(link.path)
                          ? 'nav-link-active'
                          : 'nav-link'
                      }`}
                    >
                      <Icon className="h-4 w-4 inline mr-1" />
                      {link.name}
                    </Link>
                  );
                })}
                
                {isAuthenticated && privateLinks.map((link) => {
                  const Icon = link.icon;
                  return (
                    <Link
                      key={link.name}
                      to={link.path}
                      className={`${
                        isActiveRoute(link.path)
                          ? 'nav-link-active'
                          : 'nav-link'
                      }`}
                    >
                      <Icon className="h-4 w-4 inline mr-1" />
                      {link.name}
                    </Link>
                  );
                })}
              </div>
            </div>
          </div>

          {/* User menu */}
          <div className="hidden md:block">
            <div className="ml-4 flex items-center md:ml-6">
              {isAuthenticated ? (
                <div className="flex items-center space-x-4">
                  {/* User info */}
                  <div className="flex items-center">
                    <UserIcon className="h-5 w-5 text-gray-400" />
                    <span className="ml-2 text-sm font-medium text-gray-700">
                      {user?.fullName}
                    </span>
                    <span className="ml-2 text-xs text-gray-500">
                      ({user?.role})
                    </span>
                  </div>

                  {/* Profile link */}
                  <Link
                    to="/profile"
                    className="nav-link"
                  >
                    Profile
                  </Link>

                  {/* Logout button */}
                  <button
                    onClick={handleLogout}
                    className="flex items-center text-gray-700 hover:text-red-600 px-3 py-2 rounded-md text-sm font-medium transition duration-200"
                  >
                    <ArrowRightOnRectangleIcon className="h-4 w-4 mr-1" />
                    Logout
                  </button>
                </div>
              ) : (
                <div className="flex items-center space-x-4">
                  <Link
                    to="/login"
                    className="btn-secondary"
                  >
                    Login
                  </Link>
                  <Link
                    to="/register"
                    className="btn-primary"
                  >
                    Register
                  </Link>
                </div>
              )}
            </div>
          </div>

          {/* Mobile menu button */}
          <div className="md:hidden flex items-center">
            <button
              onClick={() => setIsMenuOpen(!isMenuOpen)}
              className="inline-flex items-center justify-center p-2 rounded-md text-gray-700 hover:text-green-600 hover:bg-gray-100 focus:outline-none focus:ring-2 focus:ring-inset focus:ring-green-500"
            >
              {isMenuOpen ? (
                <XMarkIcon className="block h-6 w-6" />
              ) : (
                <Bars3Icon className="block h-6 w-6" />
              )}
            </button>
          </div>
        </div>
      </div>

      {/* Mobile menu */}
      {isMenuOpen && (
        <div className="md:hidden">
          <div className="px-2 pt-2 pb-3 space-y-1 sm:px-3">
            {publicLinks.map((link) => {
              const Icon = link.icon;
              return (
                <Link
                  key={link.name}
                  to={link.path}
                  onClick={() => setIsMenuOpen(false)}
                  className={`${
                    isActiveRoute(link.path)
                      ? 'nav-link-active'
                      : 'nav-link'
                  } block`}
                >
                  <Icon className="h-4 w-4 inline mr-1" />
                  {link.name}
                </Link>
              );
            })}
            
            {isAuthenticated && privateLinks.map((link) => {
              const Icon = link.icon;
              return (
                <Link
                  key={link.name}
                  to={link.path}
                  onClick={() => setIsMenuOpen(false)}
                  className={`${
                    isActiveRoute(link.path)
                      ? 'nav-link-active'
                      : 'nav-link'
                  } block`}
                >
                  <Icon className="h-4 w-4 inline mr-1" />
                  {link.name}
                </Link>
              );
            })}
          </div>

          {/* Mobile user menu */}
          <div className="pt-4 pb-3 border-t border-gray-200">
            {isAuthenticated ? (
              <div className="px-2 space-y-1">
                <div className="px-3 py-2">
                  <div className="text-base font-medium text-gray-800">{user?.fullName}</div>
                  <div className="text-sm text-gray-500">{user?.email}</div>
                  <div className="text-xs text-gray-400">Role: {user?.role}</div>
                </div>
                <Link
                  to="/profile"
                  onClick={() => setIsMenuOpen(false)}
                  className="nav-link block"
                >
                  Profile
                </Link>
                <button
                  onClick={handleLogout}
                  className="w-full text-left nav-link text-red-600 hover:text-red-700"
                >
                  <ArrowRightOnRectangleIcon className="h-4 w-4 inline mr-1" />
                  Logout
                </button>
              </div>
            ) : (
              <div className="px-2 space-y-1">
                <Link
                  to="/login"
                  onClick={() => setIsMenuOpen(false)}
                  className="btn-secondary block text-center"
                >
                  Login
                </Link>
                <Link
                  to="/register"
                  onClick={() => setIsMenuOpen(false)}
                  className="btn-primary block text-center"
                >
                  Register
                </Link>
              </div>
            )}
          </div>
        </div>
      )}
    </nav>
  );
};

export default Navbar;
