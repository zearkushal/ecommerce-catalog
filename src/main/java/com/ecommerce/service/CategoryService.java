package com.ecommerce.service;

import com.ecommerce.dao.CategoryDAO;
import com.ecommerce.model.Category;

import java.sql.SQLException;
import java.util.List;

public class CategoryService {

    private final CategoryDAO categoryDAO;

    public CategoryService() {
        this.categoryDAO = new CategoryDAO();
    }

    // Retrieve all categories
    public List<Category> getAllCategories() throws SQLException {
        return categoryDAO.getAllCategories();
    }

    // Add a new category
    public int addCategory(Category category) throws SQLException {

        if (category == null) {
            throw new IllegalArgumentException("Category cannot be null.");
        }

        if (category.getCategoryName() == null ||
                category.getCategoryName().isBlank()) {
            throw new IllegalArgumentException("Category name is required.");
        }

        return categoryDAO.addCategory(category);
    }

    // Retrieve a category by ID
    public Category getCategoryById(int categoryId) throws SQLException {

        if (categoryId <= 0) {
            throw new IllegalArgumentException("Invalid category ID.");
        }

        return categoryDAO.getCategoryById(categoryId);
    }

    // Update an existing category
    public boolean updateCategory(Category category) throws SQLException {

        if (category == null) {
            throw new IllegalArgumentException("Category cannot be null.");
        }

        if (category.getCategoryId() <= 0) {
            throw new IllegalArgumentException("Invalid category ID.");
        }

        if (category.getCategoryName() == null ||
                category.getCategoryName().isBlank()) {
            throw new IllegalArgumentException("Category name is required.");
        }

        return categoryDAO.updateCategory(category);
    }

    // Delete a category
    public boolean deleteCategory(int categoryId) throws SQLException {

        if (categoryId <= 0) {
            throw new IllegalArgumentException("Invalid category ID.");
        }

        return categoryDAO.deleteCategory(categoryId);
    }
}