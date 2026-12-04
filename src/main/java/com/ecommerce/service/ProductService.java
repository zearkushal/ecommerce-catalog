
package com.ecommerce.service;

import com.ecommerce.dao.ProductDAO;
import com.ecommerce.model.Product;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class ProductService {

    private final ProductDAO productDAO;

    public ProductService() {
        this.productDAO = new ProductDAO();
    }

    // Retrieve all products
    public List<Product> getAllProducts() throws SQLException {
        return productDAO.getAllProducts();
    }

    // Retrieve a product by ID
    public Product getProductById(int productId) throws SQLException {

        if (productId <= 0) {
            throw new IllegalArgumentException("Invalid product ID.");
        }

        return productDAO.getProductById(productId);
    }

    // Add a new product
    public int addProduct(Product product) throws SQLException {

        validateProduct(product);

        return productDAO.addProduct(product);
    }

    // Validate product information
    private void validateProduct(Product product) {

        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }

        if (product.getProductName() == null ||
                product.getProductName().isBlank()) {
            throw new IllegalArgumentException("Product name is required.");
        }

        if (product.getPrice() == null ||
                product.getPrice().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }

        if (product.getStockQuantity() < 0) {
            throw new IllegalArgumentException("Stock cannot be negative.");
        }

        if (product.getCategoryId() <= 0) {
            throw new IllegalArgumentException("A valid category is required.");
        }
    }

    // Update an existing product
    public boolean updateProduct(Product product) throws SQLException {

        validateProduct(product);

        if (product.getProductId() <= 0) {
            throw new IllegalArgumentException("Invalid product ID.");
        }

        return productDAO.updateProduct(product);
    }

    // Delete a product
    public boolean deleteProduct(int productId) throws SQLException {

        if (productId <= 0) {
            throw new IllegalArgumentException("Invalid product ID.");
        }

        return productDAO.deleteProduct(productId);
    }
}
