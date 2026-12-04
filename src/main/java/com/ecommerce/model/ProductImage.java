
package com.ecommerce.model;

public class ProductImage {

    private int imageId;
    private int productId;
    private String imagePath;
    private String altText;
    private boolean primaryImage;
    private int displayOrder;

    // Default constructor
    public ProductImage() {
    }

    // Parameterized constructor
    public ProductImage(int imageId, int productId,
                        String imagePath, String altText,
                        boolean primaryImage, int displayOrder) {

        this.imageId = imageId;
        this.productId = productId;
        this.imagePath = imagePath;
        this.altText = altText;
        this.primaryImage = primaryImage;
        this.displayOrder = displayOrder;
    }

    // Getters and setters
    public int getImageId() {
        return imageId;
    }

    public void setImageId(int imageId) {
        this.imageId = imageId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public String getAltText() {
        return altText;
    }

    public void setAltText(String altText) {
        this.altText = altText;
    }

    public boolean isPrimaryImage() {
        return primaryImage;
    }

    public void setPrimaryImage(boolean primaryImage) {
        this.primaryImage = primaryImage;
    }

    public int getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(int displayOrder) {
        this.displayOrder = displayOrder;
    }
}
