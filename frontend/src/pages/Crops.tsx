import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import toast from 'react-hot-toast';

const API_BASE_URL = 'http://localhost:8080/api';

/**
 * Type definitions for Crop
 */
interface Crop {
  id: number;
  cropName: string;
  description: string;
  pricePerUnit: number;
  availableQuantity: number;
  unitType: string;
  cropType: string;
  harvestDate?: string;
  expiryDate?: string;
  location?: string;
  organicCertified: boolean;
  qualityGrade?: string;
  imageUrl?: string;
  available: boolean;
  seller: {
    id: number;
    fullName: string;
  };
  createdAt: string;
}

/**
 * Crops page component for FarmArt application
 * Displays list of crops available for purchase with filtering and search
 * 
 * @author FarmArt Team
 * @version 1.0.0
 */
const Crops: React.FC = () => {
  const [crops, setCrops] = useState<Crop[]>([]);
  const [loading, setLoading] = useState(true);
  const [searchTerm, setSearchTerm] = useState('');
  const [selectedType, setSelectedType] = useState('');
  const [selectedUnit, setSelectedUnit] = useState('');
  const [organicOnly, setOrganicOnly] = useState(false);
  const [sortBy, setSortBy] = useState('createdAt');
  const [sortOrder, setSortOrder] = useState('desc');
  const [currentPage, setCurrentPage] = useState(0);
  const [totalPages, setTotalPages] = useState(0);

  const cropTypes = [
    'GRAINS', 'VEGETABLES', 'FRUITS', 'PULSES', 
    'OILSEEDS', 'SPICES', 'FIBER', 'SUGARCANE', 'OTHER'
  ];

  const unitTypes = [
    'KILOGRAM', 'TON', 'QUINTAL', 'BAG', 
    'BASKET', 'BUNCH', 'DOZEN', 'PIECE', 'LITER', 'OTHER'
  ];

  /**
   * Fetch crops from API
   */
  const fetchCrops = async () => {
    try {
      setLoading(true);
      const params = new URLSearchParams({
        page: currentPage.toString(),
        size: '12',
        sort: sortBy,
        direction: sortOrder,
      });

      if (searchTerm) {
        params.append('search', searchTerm);
      }

      if (selectedType) {
        params.append('type', selectedType);
      }

      if (selectedUnit) {
        params.append('unit', selectedUnit);
      }

      if (organicOnly) {
        params.append('organic', 'true');
      }

      const response = await fetch(`${API_BASE_URL}/crops/public?${params}`);
      const data = await response.json();

      if (response.ok) {
        setCrops(data.crops || []);
        setTotalPages(data.totalPages || 0);
      } else {
        toast.error('Failed to fetch crops');
      }
    } catch (error) {
      toast.error('Error fetching crops');
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchCrops();
  }, [currentPage, sortBy, sortOrder, searchTerm, selectedType, selectedUnit, organicOnly]);

  /**
   * Handle search
   */
  const handleSearch = (e: React.FormEvent) => {
    e.preventDefault();
    setCurrentPage(0);
    fetchCrops();
  };

  /**
   * Handle type change
   */
  const handleTypeChange = (type: string) => {
    setSelectedType(type);
    setCurrentPage(0);
  };

  /**
   * Handle unit change
   */
  const handleUnitChange = (unit: string) => {
    setSelectedUnit(unit);
    setCurrentPage(0);
  };

  /**
   * Handle sort change
   */
  const handleSortChange = (field: string) => {
    if (sortBy === field) {
      setSortOrder(sortOrder === 'asc' ? 'desc' : 'asc');
    } else {
      setSortBy(field);
      setSortOrder('desc');
    }
    setCurrentPage(0);
  };

  /**
   * Format price
   */
  const formatPrice = (price: number) => {
    return new Intl.NumberFormat('en-IN', {
      style: 'currency',
      currency: 'INR',
    }).format(price);
  };

  /**
   * Format date
   */
  const formatDate = (dateString: string) => {
    return new Date(dateString).toLocaleDateString('en-IN');
  };

  return (
    <div className="min-h-screen bg-gray-50">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
        {/* Header */}
        <div className="mb-8">
          <h1 className="text-3xl font-bold text-gray-900 mb-2">
            Fresh Crops Marketplace
          </h1>
          <p className="text-gray-600">
            Buy fresh crops directly from farmers at competitive prices
          </p>
        </div>

        {/* Search and Filters */}
        <div className="bg-white p-6 rounded-lg shadow-md mb-8">
          <form onSubmit={handleSearch} className="space-y-4">
            <div className="flex flex-col md:flex-row gap-4">
              {/* Search */}
              <div className="flex-1">
                <input
                  type="text"
                  placeholder="Search crops..."
                  value={searchTerm}
                  onChange={(e) => setSearchTerm(e.target.value)}
                  className="input-field"
                />
              </div>

              {/* Type Filter */}
              <div className="md:w-48">
                <select
                  value={selectedType}
                  onChange={(e) => handleTypeChange(e.target.value)}
                  className="input-field"
                >
                  <option value="">All Types</option>
                  {cropTypes.map((type) => (
                    <option key={type} value={type}>
                      {type.charAt(0) + type.slice(1).toLowerCase()}
                    </option>
                  ))}
                </select>
              </div>

              {/* Unit Filter */}
              <div className="md:w-48">
                <select
                  value={selectedUnit}
                  onChange={(e) => handleUnitChange(e.target.value)}
                  className="input-field"
                >
                  <option value="">All Units</option>
                  {unitTypes.map((unit) => (
                    <option key={unit} value={unit}>
                      {unit.charAt(0) + unit.slice(1).toLowerCase()}
                    </option>
                  ))}
                </select>
              </div>

              {/* Search Button */}
              <button
                type="submit"
                className="btn-primary"
              >
                Search
              </button>
            </div>

            {/* Additional Filters */}
            <div className="flex flex-wrap items-center gap-4">
              <label className="flex items-center">
                <input
                  type="checkbox"
                  checked={organicOnly}
                  onChange={(e) => {
                    setOrganicOnly(e.target.checked);
                    setCurrentPage(0);
                  }}
                  className="mr-2"
                />
                <span className="text-sm text-gray-700">Organic Only</span>
              </label>
            </div>
          </form>

          {/* Sort Options */}
          <div className="flex flex-wrap gap-2 mt-4">
            <span className="text-sm text-gray-600">Sort by:</span>
            {['cropName', 'pricePerUnit', 'createdAt'].map((field) => (
              <button
                key={field}
                onClick={() => handleSortChange(field)}
                className={`px-3 py-1 text-sm rounded ${
                  sortBy === field
                    ? 'bg-green-600 text-white'
                    : 'bg-gray-200 text-gray-700 hover:bg-gray-300'
                }`}
              >
                {field === 'cropName' ? 'Name' : field === 'pricePerUnit' ? 'Price' : 'Date'}
                {sortBy === field && (
                  <span className="ml-1">
                    {sortOrder === 'asc' ? '↑' : '↓'}
                  </span>
                )}
              </button>
            ))}
          </div>
        </div>

        {/* Loading State */}
        {loading ? (
          <div className="flex justify-center items-center h-64">
            <div className="loading-spinner"></div>
          </div>
        ) : (
          <>
            {/* Crops Grid */}
            {crops.length === 0 ? (
              <div className="text-center py-12">
                <div className="text-gray-500 text-lg mb-4">
                  No crops found
                </div>
                <p className="text-gray-400">
                  Try adjusting your search or filters
                </p>
              </div>
            ) : (
              <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-6">
                {crops.map((crop) => (
                  <div key={crop.id} className="product-card">
                    {/* Crop Image */}
                    <div className="h-48 bg-gray-200 flex items-center justify-center">
                      {crop.imageUrl ? (
                        <img
                          src={crop.imageUrl}
                          alt={crop.cropName}
                          className="h-full w-full object-cover"
                        />
                      ) : (
                        <svg
                          className="h-12 w-12 text-gray-400"
                          fill="none"
                          viewBox="0 0 24 24"
                          stroke="currentColor"
                        >
                          <path
                            strokeLinecap="round"
                            strokeLinejoin="round"
                            strokeWidth={2}
                            d="M20 7l-8-4-8 4m16 0l-8 4m8-4v10l-8 4m0-10L4 7m8 4v10M4 7v10l8 4"
                          />
                        </svg>
                      )}
                    </div>

                    {/* Crop Info */}
                    <div className="p-4">
                      <div className="flex justify-between items-start mb-2">
                        <h3 className="text-lg font-semibold text-gray-900 line-clamp-2">
                          {crop.cropName}
                        </h3>
                        <div className="flex flex-col gap-1">
                          {crop.organicCertified && (
                            <span className="text-xs bg-green-100 text-green-800 px-2 py-1 rounded">
                              Organic
                            </span>
                          )}
                          <span className="text-xs bg-blue-100 text-blue-800 px-2 py-1 rounded">
                            {crop.cropType}
                          </span>
                        </div>
                      </div>

                      <p className="text-gray-600 text-sm mb-3 line-clamp-2">
                        {crop.description}
                      </p>

                      <div className="flex justify-between items-center mb-2">
                        <span className="text-xl font-bold text-green-600">
                          {formatPrice(crop.pricePerUnit)} / {crop.unitType}
                        </span>
                        <span className="text-sm text-gray-500">
                          {crop.availableQuantity} {crop.unitType} available
                        </span>
                      </div>

                      {crop.qualityGrade && (
                        <div className="text-xs text-gray-500 mb-2">
                          Grade: {crop.qualityGrade}
                        </div>
                      )}

                      {crop.location && (
                        <div className="text-xs text-gray-500 mb-3">
                          📍 {crop.location}
                        </div>
                      )}

                      <div className="text-xs text-gray-500 mb-3">
                        Seller: {crop.seller.fullName}
                      </div>

                      {crop.harvestDate && (
                        <div className="text-xs text-gray-500 mb-3">
                          Harvested: {formatDate(crop.harvestDate)}
                        </div>
                      )}

                      {/* Action Buttons */}
                      <div className="flex gap-2">
                        <Link
                          to={`/crops/${crop.id}`}
                          className="flex-1 text-center bg-blue-600 hover:bg-blue-700 text-white font-medium py-2 px-3 rounded text-sm transition duration-200"
                        >
                          View Details
                        </Link>
                        <button
                          className="bg-green-600 hover:bg-green-700 text-white font-medium py-2 px-3 rounded text-sm transition duration-200"
                          onClick={() => toast('Order functionality coming soon!')}
                        >
                          Order Now
                        </button>
                      </div>
                    </div>
                  </div>
                ))}
              </div>
            )}

            {/* Pagination */}
            {totalPages > 1 && (
              <div className="flex justify-center mt-8">
                <div className="flex space-x-2">
                  <button
                    onClick={() => setCurrentPage(Math.max(0, currentPage - 1))}
                    disabled={currentPage === 0}
                    className="px-3 py-2 border border-gray-300 rounded-md text-sm disabled:opacity-50"
                  >
                    Previous
                  </button>
                  
                  {[...Array(totalPages)].map((_, index) => (
                    <button
                      key={index}
                      onClick={() => setCurrentPage(index)}
                      className={`px-3 py-2 border rounded-md text-sm ${
                        currentPage === index
                          ? 'bg-green-600 text-white border-green-600'
                          : 'border-gray-300 hover:bg-gray-50'
                      }`}
                    >
                      {index + 1}
                    </button>
                  ))}

                  <button
                    onClick={() => setCurrentPage(Math.min(totalPages - 1, currentPage + 1))}
                    disabled={currentPage === totalPages - 1}
                    className="px-3 py-2 border border-gray-300 rounded-md text-sm disabled:opacity-50"
                  >
                    Next
                  </button>
                </div>
              </div>
            )}
          </>
        )}
      </div>
    </div>
  );
};

export default Crops;
