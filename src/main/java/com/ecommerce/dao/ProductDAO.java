
package com.ecommerce.dao;

import com.ecommerce.config.DatabaseConnection;
import com.ecommerce.model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    public List<Product> getAllProducts() throws SQLException {

        List<Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Product product = new Product();

                product.setProductId(resultSet.getInt("product_id"));
                product.setProductName(resultSet.getString("product_name"));
                product.setDescription(resultSet.getString("description"));
                product.setPrice(resultSet.getBigDecimal("price"));
                product.setStockQuantity(resultSet.getInt("stock_quantity"));
                product.setCategoryId(resultSet.getInt("category_id"));
                product.setCreatedAt(resultSet.getTimestamp("created_at"));

                products.add(product);
            }
        }

        return products;
    }

    // Add a new product
    public int addProduct(Product product) throws SQLException {

        String sql = """
                INSERT INTO products
                (product_name, description, price, stock_quantity, category_id)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(
                        sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, product.getProductName());
            statement.setString(2, product.getDescription());
            statement.setBigDecimal(3, product.getPrice());
            statement.setInt(4, product.getStockQuantity());
            statement.setInt(5, product.getCategoryId());

            int affectedRows = statement.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet resultSet = statement.getGeneratedKeys()) {
                    if (resultSet.next()) {
                        return resultSet.getInt(1);
                    }
                }
            }
        }

        return -1;
    }

    // Update an existing product
    public boolean updateProduct(Product product) throws SQLException {

        String sql = """
                UPDATE products
                SET product_name = ?,
                    description = ?,
                    price = ?,
                    stock_quantity = ?,
                    category_id = ?
                WHERE product_id = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, product.getProductName());
            statement.setString(2, product.getDescription());
            statement.setBigDecimal(3, product.getPrice());
            statement.setInt(4, product.getStockQuantity());
            statement.setInt(5, product.getCategoryId());
            statement.setInt(6, product.getProductId());

            return statement.executeUpdate() > 0;
        }
    }

    // Retrieve a product by its ID
    public Product getProductById(int productId) throws SQLException {

        String sql = """
                SELECT * FROM products
                WHERE product_id = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, productId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    Product product = new Product();

                    product.setProductId(resultSet.getInt("product_id"));
                    product.setProductName(resultSet.getString("product_name"));
                    product.setDescription(resultSet.getString("description"));
                    product.setPrice(resultSet.getBigDecimal("price"));
                    product.setStockQuantity(resultSet.getInt("stock_quantity"));
                    product.setCategoryId(resultSet.getInt("category_id"));
                    product.setCreatedAt(resultSet.getTimestamp("created_at"));

                    return product;
                }
            }
        }

        return null;
    }

    // Delete a product by its ID
    public boolean deleteProduct(int productId) throws SQLException {

        String sql = """
                DELETE FROM products
                WHERE product_id = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, productId);

            return statement.executeUpdate() > 0;
        }
    }
}
