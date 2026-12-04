package com.ecommerce.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductImageServiceTest {

    private final ProductImageService imageService = new ProductImageService();

    @Test
    void shouldRejectInvalidProductId() {

        assertThrows(
                IllegalArgumentException.class,
                () -> imageService.getImagesByProductId(0));
    }

    @Test
    void shouldRejectNegativeProductId() {

        assertThrows(
                IllegalArgumentException.class,
                () -> imageService.getImagesByProductId(-5));
    }
}