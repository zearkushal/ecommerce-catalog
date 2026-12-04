
package com.ecommerce.search;

import com.ecommerce.model.Product;
import com.ecommerce.search.BM25Search;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BM25SearchTest {

    private final BM25Search bm25Search = new BM25Search();

    // Create sample products for testing
    private Product createProduct(
            int id,
            String name,
            String description) {

        Product product = new Product();

        product.setProductId(id);
        product.setProductName(name);
        product.setDescription(description);
        product.setPrice(new BigDecimal("1000.00"));
        product.setStockQuantity(10);

        return product;
    }

    @Test
    void shouldReturnProductsRankedByRelevance() {

        Product product1 = createProduct(
                1,
                "Wireless Headphones",
                "Wireless headphones with excellent sound quality");

        Product product2 = createProduct(
                2,
                "Wireless Mouse",
                "Wireless computer mouse");

        Product product3 = createProduct(
                3,
                "Mechanical Keyboard",
                "Gaming keyboard with mechanical switches");

        List<Product> products = List.of(
                product1,
                product2,
                product3);

        List<Product> results = bm25Search.searchProducts(products, "wireless headphones");

        assertFalse(results.isEmpty());

        assertEquals(1, results.get(0).getProductId());

        assertTrue(results.size() < products.size());
    }

    @Test
    void shouldReturnEmptyListForUnmatchedQuery() {

        List<Product> products = List.of(
                createProduct(
                        1,
                        "Wireless Headphones",
                        "High quality audio"));

        List<Product> results = bm25Search.searchProducts(products, "refrigerator");

        assertTrue(results.isEmpty());
    }

    @Test
    void shouldReturnEmptyListForEmptyQuery() {

        List<Product> products = List.of(
                createProduct(
                        1,
                        "Wireless Headphones",
                        "High quality audio"));

        List<Product> results = bm25Search.searchProducts(products, "");

        assertTrue(results.isEmpty());
    }

    @Test
    void shouldReturnEmptyListForEmptyProductList() {

        List<Product> results = bm25Search.searchProducts(
                List.of(),
                "wireless");

        assertTrue(results.isEmpty());
    }

    @Test
    void shouldHandleNullProductList() {

        List<Product> results = bm25Search.searchProducts(null, "wireless");

        assertTrue(results.isEmpty());
    }

    @Test
    void shouldReturnEmptyListForNullQuery() {

        List<Product> products = List.of(
                createProduct(1, "Wireless Headphones", "High quality audio"));

        List<Product> results = bm25Search.searchProducts(products, null);

        assertTrue(results.isEmpty());
    }

    @Test
    void shouldReturnEmptyListForWhitespaceQuery() {

        List<Product> products = List.of(
                createProduct(1, "Wireless Headphones", "High quality audio"));

        List<Product> results = bm25Search.searchProducts(products, "   ");

        assertTrue(results.isEmpty());
    }

    @Test
    void shouldHandleRepeatedQueryTerms() {

        List<Product> products = List.of(
                createProduct(1, "Wireless Headphones", "Bluetooth audio"),
                createProduct(2, "Wireless Mouse", "Computer accessory"));

        List<Product> results = bm25Search.searchProducts(products, "wireless wireless wireless");

        assertEquals(2, results.size());
        assertEquals(1, results.get(0).getProductId());
    }

}
