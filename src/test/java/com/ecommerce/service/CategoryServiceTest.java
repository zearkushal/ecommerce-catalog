package com.ecommerce.service;

import com.ecommerce.model.Category;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CategoryServiceTest {

    private final CategoryService categoryService = new CategoryService();

    @Test
    void shouldRejectNullCategory() {

        assertThrows(
                IllegalArgumentException.class,
                () -> categoryService.addCategory(null));
    }

    @Test
    void shouldRejectCategoryWithEmptyName() {

        Category category = new Category();

        category.setCategoryName("");
        category.setDescription("Test description");

        assertThrows(
                IllegalArgumentException.class,
                () -> categoryService.addCategory(category));
    }

    @Test
    void shouldRejectInvalidCategoryId() {

        assertThrows(
                IllegalArgumentException.class,
                () -> categoryService.getCategoryById(0));
    }

    @Test
    void shouldRejectNullCategoryDuringUpdate() {

        assertThrows(
                IllegalArgumentException.class,
                () -> categoryService.updateCategory(null));
    }

    @Test
    void shouldRejectCategoryWithInvalidIdDuringUpdate() {

        Category category = new Category();

        category.setCategoryId(0);
        category.setCategoryName("Test Category");
        category.setDescription("Test description");

        assertThrows(
                IllegalArgumentException.class,
                () -> categoryService.updateCategory(category));
    }

    @Test
    void shouldRejectInvalidCategoryIdDuringDeletion() {

        assertThrows(
                IllegalArgumentException.class,
                () -> categoryService.deleteCategory(-1));
    }
}