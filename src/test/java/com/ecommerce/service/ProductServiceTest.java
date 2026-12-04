package com.ecommerce.service;

import com.ecommerce.model.Product;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {

    private final ProductService productService = new ProductService();

    @Test
    void shouldRejectProductWithEmptyName() {

        Product product = new Product();

        product.setProductName("");
        product.setPrice(new BigDecimal("100"));
        product.setStockQuantity(10);
        product.setCategoryId(1);

        assertThrows(
                IllegalArgumentException.class,
                () -> productService.addProduct(product));
    }

    @Test
    void shouldRejectProductWithNegativePrice() {

        Product product = new Product();

        product.setProductName("Test Product");
        product.setPrice(new BigDecimal("-100"));
        product.setStockQuantity(10);
        product.setCategoryId(1);

        assertThrows(
                IllegalArgumentException.class,
                () -> productService.addProduct(product));
    }

    @Test
    void shouldRejectProductWithNegativeStock() {

        Product product = new Product();

        product.setProductName("Test Product");
        product.setPrice(new BigDecimal("100"));
        product.setStockQuantity(-5);
        product.setCategoryId(1);

        assertThrows(
                IllegalArgumentException.class,
                () -> productService.addProduct(product));
    }

    @Test
    void shouldRejectInvalidProductId() {

        assertThrows(
                IllegalArgumentException.class,
                () -> productService.getProductById(0));
    }

    @Test
    void shouldRejectNullProduct() {

        assertThrows(
                IllegalArgumentException.class,
                () -> productService.addProduct(null));
    }

    @Test
    void shouldRejectInvalidCategoryId() {

        Product product = new Product();

        product.setProductName("Test Product");
        product.setPrice(new BigDecimal("100"));
        product.setStockQuantity(10);
        product.setCategoryId(0);

        assertThrows(
                IllegalArgumentException.class,
                () -> productService.addProduct(product));
    }

    @Test
    void shouldRejectInvalidDeleteProductId() {

        assertThrows(
                IllegalArgumentException.class,
                () -> productService.deleteProduct(-1));
    }

    @Test
    void shouldRejectProductWithInvalidIdDuringUpdate() {

        Product product = new Product();

        product.setProductId(0);
        product.setProductName("Test Product");
        product.setPrice(new BigDecimal("100"));
        product.setStockQuantity(10);
        product.setCategoryId(1);

        assertThrows(
                IllegalArgumentException.class,
                () -> productService.updateProduct(product));
    }

    @Test
    void shouldRejectNullProductDuringUpdate() {

        assertThrows(
                IllegalArgumentException.class,
                () -> productService.updateProduct(null));
    }
}