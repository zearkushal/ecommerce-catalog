
package com.ecommerce.dao;

import com.ecommerce.config.DatabaseConnection;
import com.ecommerce.model.Category;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAO {

    public List<Category> getAllCategories() throws SQLException {

        List<Category> categories = new ArrayList<>();

        String sql = "SELECT * FROM categories";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Category category = new Category();

                category.setCategoryId(
                        resultSet.getInt("category_id"));

                category.setCategoryName(
                        resultSet.getString("category_name"));

                category.setDescription(
                        resultSet.getString("description"));

                categories.add(category);
            }
        }

        return categories;
    }

    // Add a new category
    public int addCategory(Category category) throws SQLException {

        String sql = """
                INSERT INTO categories (category_name, description)
                VALUES (?, ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(
                        sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, category.getCategoryName());
            statement.setString(2, category.getDescription());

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

    // Retrieve a category by its ID
    public Category getCategoryById(int categoryId) throws SQLException {

        String sql = """
                SELECT * FROM categories
                WHERE category_id = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, categoryId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    Category category = new Category();

                    category.setCategoryId(resultSet.getInt("category_id"));
                    category.setCategoryName(resultSet.getString("category_name"));
                    category.setDescription(resultSet.getString("description"));

                    return category;
                }
            }
        }

        return null;
    }

    // Update an existing category
    public boolean updateCategory(Category category) throws SQLException {

        String sql = """
                UPDATE categories
                SET category_name = ?,
                    description = ?
                WHERE category_id = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, category.getCategoryName());
            statement.setString(2, category.getDescription());
            statement.setInt(3, category.getCategoryId());

            return statement.executeUpdate() > 0;
        }
    }

    // Delete a category by its ID
    public boolean deleteCategory(int categoryId) throws SQLException {

        String sql = """
                DELETE FROM categories
                WHERE category_id = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, categoryId);

            return statement.executeUpdate() > 0;
        }
    }
}
