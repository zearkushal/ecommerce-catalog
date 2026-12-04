package com.ecommerce.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;
import com.ecommerce.dao.ProductImageDAO;
import com.ecommerce.model.ProductImage;

import java.sql.SQLException;
import java.util.List;

public class ProductImageService {

    private final ProductImageDAO productImageDAO;

    public ProductImageService() {
        this.productImageDAO = new ProductImageDAO();
    }

    // Retrieve images associated with a product
    public List<ProductImage> getImagesByProductId(int productId)
            throws SQLException {

        if (productId <= 0) {
            throw new IllegalArgumentException("Invalid product ID.");
        }

        return productImageDAO.getImagesByProductId(productId);
    }

    public boolean uploadProductImage(
            int productId,
            Path sourceFile,
            String altText,
            boolean isPrimary,
            int displayOrder) throws SQLException, IOException {

        if (productId <= 0) {
            throw new IllegalArgumentException("Invalid product ID.");
        }

        if (sourceFile == null || !Files.isRegularFile(sourceFile)) {
            throw new IllegalArgumentException("Invalid image file.");
        }

        if (Files.size(sourceFile) > 5 * 1024 * 1024) {
            throw new IllegalArgumentException("Image must be 5 MB or smaller.");
        }

        String contentType = Files.probeContentType(sourceFile);

        if (contentType == null || !contentType.startsWith("image/")) {
            throw new IllegalArgumentException("Only image files are allowed.");
        }

        if (displayOrder < 1) {
            throw new IllegalArgumentException("Invalid display order.");
        }

        String originalName = sourceFile.getFileName().toString();
        String extension = "";

        int dotIndex = originalName.lastIndexOf('.');

        if (dotIndex >= 0) {
            extension = originalName.substring(dotIndex).toLowerCase();
        }

        if (!extension.matches("\\.(jpg|jpeg|png|gif|webp)")) {
            throw new IllegalArgumentException("Unsupported image format.");
        }

        Path uploadDirectory = Paths.get("uploads", "products");

        Files.createDirectories(uploadDirectory);

        String uniqueName = UUID.randomUUID() + extension;

        Path destination = uploadDirectory.resolve(uniqueName);

        Files.copy(
                sourceFile,
                destination,
                StandardCopyOption.COPY_ATTRIBUTES);

        ProductImage image = new ProductImage();

        image.setProductId(productId);
        image.setImagePath("uploads/products/" + uniqueName);
        image.setAltText(altText);
        image.setPrimaryImage(isPrimary);
        image.setDisplayOrder(displayOrder);

        try {
            return productImageDAO.addProductImage(image);
        } catch (SQLException e) {
            Files.deleteIfExists(destination);
            throw e;
        }
    }

}