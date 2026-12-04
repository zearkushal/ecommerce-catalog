
package com.ecommerce.dao;

import com.ecommerce.config.DatabaseConnection;
import com.ecommerce.model.ProductImage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductImageDAO {

    public List<ProductImage> getImagesByProductId(int productId)

            throws SQLException {

        List<ProductImage> images = new ArrayList<>();

        String sql = """
                SELECT * FROM product_images
                WHERE product_id = ?
                ORDER BY display_order ASC
                """;

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, productId);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {

                    ProductImage image = new ProductImage();

                    image.setImageId(resultSet.getInt("image_id"));
                    image.setProductId(resultSet.getInt("product_id"));
                    image.setImagePath(resultSet.getString("image_path"));
                    image.setAltText(resultSet.getString("alt_text"));
                    image.setPrimaryImage(resultSet.getBoolean("is_primary"));
                    image.setDisplayOrder(resultSet.getInt("display_order"));

                    images.add(image);
                }
            }
        }

        return images;
    }

    public boolean addProductImage(ProductImage image)
            throws SQLException {

        String sql = """
                INSERT INTO product_images
                (product_id, image_path, alt_text, is_primary, display_order)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, image.getProductId());
            statement.setString(2, image.getImagePath());
            statement.setString(3, image.getAltText());
            statement.setBoolean(4, image.isPrimaryImage());
            statement.setInt(5, image.getDisplayOrder());

            return statement.executeUpdate() > 0;
        }
    }

}
