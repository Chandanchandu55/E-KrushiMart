import React, { useState, useEffect } from 'react';
import { useParams, Link } from 'react-router-dom';
import toast from 'react-hot-toast';

const API_BASE_URL = 'http://localhost:8080/api';

/**
 * Type definitions for Blog
 */
interface Blog {
  id: number;
  title: string;
  content: string;
  summary?: string;
  featuredImage?: string;
  authorName: string;
  category: string;
  viewCount: number;
  published: boolean;
  publishedAt: string;
  createdAt: string;
}

/**
 * BlogDetail page component for FarmArt application
 * Displays full blog article with comments and related articles
 * 
 * @author FarmArt Team
 * @version 1.0.0
 */
const BlogDetail: React.FC = () => {
  const { id } = useParams<{ id: string }>();
  const [blog, setBlog] = useState<Blog | null>(null);
  const [loading, setLoading] = useState(true);
  const [relatedBlogs, setRelatedBlogs] = useState<Blog[]>([]);

  /**
   * Fetch blog details
   */
  const fetchBlog = async () => {
    if (!id) return;

    try {
      setLoading(true);
      const response = await fetch(`${API_BASE_URL}/blogs/public/${id}`);
      
      if (response.ok) {
        const blogData = await response.json();
        setBlog(blogData);
        
        // Fetch related blogs by category
        fetchRelatedBlogs(blogData.category);
      } else {
        toast.error('Failed to fetch blog');
      }
    } catch (error) {
      toast.error('Error fetching blog');
    } finally {
      setLoading(false);
    }
  };

  /**
   * Fetch related blogs
   */
  const fetchRelatedBlogs = async (category: string) => {
    try {
      const response = await fetch(`${API_BASE_URL}/blogs/public/category/${category}?size=3`);
      const data = await response.json();
      
      if (response.ok) {
        setRelatedBlogs(data.blogs || []);
      }
    } catch (error) {
      // Silently fail for related blogs
    }
  };

  useEffect(() => {
    fetchBlog();
  }, [id]);

  /**
   * Format date
   */
  const formatDate = (dateString: string) => {
    return new Date(dateString).toLocaleDateString('en-IN', {
      year: 'numeric',
      month: 'long',
      day: 'numeric',
    });
  };

  /**
   * Format category name
   */
  const formatCategory = (category: string) => {
    return category.replace('_', ' ').toLowerCase();
  };

  if (loading) {
    return (
      <div className="min-h-screen flex items-center justify-center">
        <div className="loading-spinner"></div>
      </div>
    );
  }

  if (!blog) {
    return (
      <div className="min-h-screen flex items-center justify-center">
        <div className="text-center">
          <h1 className="text-2xl font-bold text-gray-900 mb-4">
            Blog Not Found
          </h1>
          <p className="text-gray-600 mb-4">
            The blog you're looking for doesn't exist or has been removed.
          </p>
          <Link
            to="/blogs"
            className="btn-primary"
          >
            Back to Blogs
          </Link>
        </div>
      </div>
    );
  }

  return (
    <div className="min-h-screen bg-gray-50">
      <div className="max-w-4xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
        {/* Breadcrumb */}
        <nav className="mb-8">
          <ol className="flex items-center space-x-2 text-sm">
            <li>
              <Link to="/" className="text-gray-500 hover:text-gray-700">
                Home
              </Link>
            </li>
            <li className="text-gray-400">/</li>
            <li>
              <Link to="/blogs" className="text-gray-500 hover:text-gray-700">
                Blogs
              </Link>
            </li>
            <li className="text-gray-400">/</li>
            <li className="text-gray-900">{blog.title}</li>
          </ol>
        </nav>

        {/* Blog Header */}
        <header className="mb-8">
          <div className="flex items-center gap-2 mb-4">
            <span className="text-xs bg-green-100 text-green-800 px-2 py-1 rounded">
              {formatCategory(blog.category)}
            </span>
            <span className="text-xs text-gray-500">
              {formatDate(blog.publishedAt)}
            </span>
            <span className="text-xs text-gray-500">
              {blog.viewCount} views
            </span>
          </div>
          
          <h1 className="text-3xl md:text-4xl font-bold text-gray-900 mb-4">
            {blog.title}
          </h1>
          
          <div className="flex items-center text-gray-600">
            <span>By {blog.authorName}</span>
          </div>
        </header>

        {/* Featured Image */}
        {blog.featuredImage && (
          <div className="mb-8">
            <img
              src={blog.featuredImage}
              alt={blog.title}
              className="w-full h-96 object-cover rounded-lg shadow-lg"
            />
          </div>
        )}

        {/* Blog Content */}
        <article className="bg-white rounded-lg shadow-md p-8 mb-8">
          <div 
            className="prose prose-lg max-w-none"
            dangerouslySetInnerHTML={{ __html: blog.content }}
          />
        </article>

        {/* Blog Actions */}
        <div className="bg-white rounded-lg shadow-md p-6 mb-8">
          <div className="flex flex-wrap gap-4 justify-center">
            <button
              className="btn-secondary"
              onClick={() => toast('Share functionality coming soon!')}
            >
              Share Article
            </button>
            <button
              className="btn-secondary"
              onClick={() => window.print()}
            >
              Print Article
            </button>
          </div>
        </div>

        {/* Related Blogs */}
        {relatedBlogs.length > 0 && (
          <section className="bg-white rounded-lg shadow-md p-8">
            <h2 className="text-2xl font-bold text-gray-900 mb-6">
              Related Articles
            </h2>
            <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
              {relatedBlogs
                .filter(relatedBlog => relatedBlog.id !== blog.id)
                .slice(0, 3)
                .map((relatedBlog) => (
                  <div key={relatedBlog.id} className="border rounded-lg p-4 hover:shadow-md transition-shadow">
                    <Link
                      to={`/blogs/${relatedBlog.id}`}
                      className="block"
                    >
                      <h3 className="font-semibold text-gray-900 mb-2 line-clamp-2 hover:text-green-600">
                        {relatedBlog.title}
                      </h3>
                      <p className="text-sm text-gray-600 mb-2 line-clamp-2">
                        {relatedBlog.summary}
                      </p>
                      <div className="text-xs text-gray-500">
                        {formatDate(relatedBlog.publishedAt)}
                      </div>
                    </Link>
                  </div>
                ))}
            </div>
          </section>
        )}

        {/* Back to Blogs */}
        <div className="text-center mt-8">
          <Link
            to="/blogs"
            className="btn-secondary"
          >
            ← Back to All Blogs
          </Link>
        </div>
      </div>
    </div>
  );
};

export default BlogDetail;
