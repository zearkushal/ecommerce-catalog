
package com.ecommerce.ui;

import java.io.IOException;
import com.ecommerce.service.ProductImageService;
import com.ecommerce.model.Category;
import com.ecommerce.model.Product;
import com.ecommerce.service.CategoryService;
import com.ecommerce.service.ProductService;
import com.ecommerce.model.ProductImage;
import java.io.File;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

import java.awt.*;

public class ProductManagementFrame extends JFrame {

    private JTable productTable;
    private DefaultTableModel tableModel;

    private ProductService productService = new ProductService();

    public ProductManagementFrame() {

        setTitle("Product Management");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Heading
        JLabel heading = new JLabel(
                "Product Management",
                SwingConstants.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 24));

        mainPanel.add(heading, BorderLayout.NORTH);

        // Table columns
        String[] columns = {
                "ID",
                "Product Name",
                "Description",
                "Price",
                "Stock",
                "Category ID"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        productTable = new JTable(tableModel);
        productTable.setRowHeight(25);

        productTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(productTable);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 15, 10));

        JButton addButton = new JButton("Add Product");
        JButton updateButton = new JButton("Update Product");
        JButton deleteButton = new JButton("Delete Product");
        JButton refreshButton = new JButton("Refresh");
        JButton viewImageButton = new JButton("View Image");
        addButton.addActionListener(e -> addProduct());
        updateButton.addActionListener(e -> updateProduct());
        deleteButton.addActionListener(e -> deleteProduct());
        refreshButton.addActionListener(e -> loadProducts());
        viewImageButton.addActionListener(e -> viewProductImage());

        buttonPanel.add(viewImageButton);
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Load products when window opens
        loadProducts();
    }

    // Retrieve and display products
    private void loadProducts() {

        try {

            tableModel.setRowCount(0);

            List<Product> products = productService.getAllProducts();

            for (Product product : products) {

                Object[] row = {
                        product.getProductId(),
                        product.getProductName(),
                        product.getDescription(),
                        product.getPrice(),
                        product.getStockQuantity(),
                        product.getCategoryId()
                };

                tableModel.addRow(row);
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load products: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Add a new product

    // Add a new product, with an optional image
    private void addProduct() {

        try {

            CategoryService categoryService = new CategoryService();

            List<Category> categories = categoryService.getAllCategories();

            if (categories.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please create a category first.",
                        "No Categories",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            JTextField nameField = new JTextField(20);
            JTextField descriptionField = new JTextField(20);
            JTextField priceField = new JTextField(20);
            JTextField stockField = new JTextField(20);

            JButton selectImageButton = new JButton("Choose Product Image");

            JLabel imagePathLabel = new JLabel("No image selected");

            final File[] selectedImage = { null };

            selectImageButton.addActionListener(e -> {

                JFileChooser fileChooser = new JFileChooser();

                FileNameExtensionFilter filter = new FileNameExtensionFilter(
                        "Image Files",
                        "jpg", "jpeg", "png", "gif", "webp");

                fileChooser.setFileFilter(filter);

                int result = fileChooser.showOpenDialog(this);

                if (result == JFileChooser.APPROVE_OPTION) {

                    selectedImage[0] = fileChooser.getSelectedFile();

                    imagePathLabel.setText(
                            selectedImage[0].getName());
                }
            });

            JComboBox<String> categoryCombo = new JComboBox<>();

            for (Category category : categories) {
                categoryCombo.addItem(category.getCategoryName());
            }

            JPanel panel = new JPanel(
                    new GridLayout(7, 2, 8, 8));

            panel.add(new JLabel("Product Name:"));
            panel.add(nameField);

            panel.add(new JLabel("Description:"));
            panel.add(descriptionField);

            panel.add(new JLabel("Price:"));
            panel.add(priceField);

            panel.add(new JLabel("Stock Quantity:"));
            panel.add(stockField);

            panel.add(new JLabel("Product Image:"));
            panel.add(selectImageButton);

            panel.add(new JLabel("Selected File:"));
            panel.add(imagePathLabel);

            panel.add(new JLabel("Category:"));
            panel.add(categoryCombo);

            int result = JOptionPane.showConfirmDialog(
                    this,
                    panel,
                    "Add New Product",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);

            if (result != JOptionPane.OK_OPTION) {
                return;
            }

            String name = nameField.getText().trim();
            String description = descriptionField.getText().trim();

            BigDecimal price = new BigDecimal(
                    priceField.getText().trim());

            int stock = Integer.parseInt(
                    stockField.getText().trim());

            int selectedIndex = categoryCombo.getSelectedIndex();

            if (selectedIndex < 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please select a category.");
                return;
            }

            int categoryId = categories.get(selectedIndex).getCategoryId();

            Product product = new Product();

            product.setProductName(name);
            product.setDescription(description);
            product.setPrice(price);
            product.setStockQuantity(stock);
            product.setCategoryId(categoryId);

            // Save product and obtain its generated ID
            int productId = productService.addProduct(product);

            // Upload image only if one was selected
            if (selectedImage[0] != null) {

                try {

                    ProductImageService imageService = new ProductImageService();

                    imageService.uploadProductImage(
                            productId,
                            selectedImage[0].toPath(),
                            name,
                            true,
                            1);

                    JOptionPane.showMessageDialog(
                            this,
                            "Product and image added successfully!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);

                } catch (SQLException | IOException | IllegalArgumentException e) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Product was created, but image upload failed:\n"
                                    + e.getMessage(),
                            "Image Upload Warning",
                            JOptionPane.WARNING_MESSAGE);
                }

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Product added successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            }

            loadProducts();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid price and stock quantity.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE);

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Invalid Product",
                    JOptionPane.ERROR_MESSAGE);

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to add product: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void viewProductImage() {

        int selectedRow = productTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a product first.",
                    "No Product Selected",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int productId = (int) tableModel.getValueAt(selectedRow, 0);

            ProductImageService imageService = new ProductImageService();

            List<ProductImage> images = imageService.getImagesByProductId(productId);

            if (images.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "This product has no images.",
                        "No Image Found",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            ProductImage selectedImage = images.get(0);

            // Prefer the primary image
            for (ProductImage image : images) {
                if (image.isPrimaryImage()) {
                    selectedImage = image;
                    break;
                }
            }

            ImageIcon originalIcon = new ImageIcon(selectedImage.getImagePath());

            if (originalIcon.getIconWidth() <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Image file could not be found:\n"
                                + selectedImage.getImagePath(),
                        "Image Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            Image scaledImage = originalIcon.getImage()
                    .getScaledInstance(
                            500,
                            400,
                            Image.SCALE_SMOOTH);

            JLabel imageLabel = new JLabel(
                    new ImageIcon(scaledImage));

            imageLabel.setHorizontalAlignment(
                    SwingConstants.CENTER);

            JOptionPane.showMessageDialog(
                    this,
                    imageLabel,
                    "Product Image",
                    JOptionPane.PLAIN_MESSAGE);

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to retrieve product image: "
                            + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Update an existing product
    private void updateProduct() {

        int selectedRow = productTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a product to update.",
                    "No Product Selected",
                    JOptionPane.WARNING_MESSAGE);

            return;
        }

        try {

            // Get selected product ID
            int productId = (int) tableModel.getValueAt(selectedRow, 0);

            // Retrieve product details
            Product product = productService.getProductById(productId);

            if (product == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Product not found.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);

                loadProducts();
                return;
            }

            // Retrieve categories
            CategoryService categoryService = new CategoryService();

            List<Category> categories = categoryService.getAllCategories();

            if (categories.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "No categories available.",
                        "Error",
                        JOptionPane.WARNING_MESSAGE);

                return;
            }

            // Create input fields with existing values
            JTextField nameField = new JTextField(product.getProductName());

            JTextField descriptionField = new JTextField(product.getDescription());

            JTextField priceField = new JTextField(product.getPrice().toString());

            JTextField stockField = new JTextField(
                    String.valueOf(product.getStockQuantity()));

            JComboBox<String> categoryCombo = new JComboBox<>();

            for (Category category : categories) {

                categoryCombo.addItem(category.getCategoryName());

                if (category.getCategoryId() == product.getCategoryId()) {

                    categoryCombo.setSelectedItem(
                            category.getCategoryName());
                }
            }

            // Form layout
            JPanel panel = new JPanel(
                    new GridLayout(5, 2, 8, 8));

            panel.add(new JLabel("Product Name:"));
            panel.add(nameField);

            panel.add(new JLabel("Description:"));
            panel.add(descriptionField);

            panel.add(new JLabel("Price:"));
            panel.add(priceField);

            panel.add(new JLabel("Stock Quantity:"));
            panel.add(stockField);

            panel.add(new JLabel("Category:"));
            panel.add(categoryCombo);

            // Display form
            int result = JOptionPane.showConfirmDialog(
                    this,
                    panel,
                    "Update Product",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);

            if (result != JOptionPane.OK_OPTION) {
                return;
            }

            // Update product values
            product.setProductName(
                    nameField.getText().trim());

            product.setDescription(
                    descriptionField.getText().trim());

            product.setPrice(
                    new BigDecimal(priceField.getText().trim()));

            product.setStockQuantity(
                    Integer.parseInt(stockField.getText().trim()));

            int selectedIndex = categoryCombo.getSelectedIndex();

            if (selectedIndex < 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please select a category.");
                return;
            }

            int categoryId = categories.get(selectedIndex).getCategoryId();

            product.setCategoryId(categoryId);

            // Save changes
            boolean updated = productService.updateProduct(product);

            if (updated) {

                JOptionPane.showMessageDialog(
                        this,
                        "Product updated successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                loadProducts();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "No product was updated.",
                        "Update Failed",
                        JOptionPane.WARNING_MESSAGE);
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid price and stock quantity.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE);

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to update product: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Delete a product
    private void deleteProduct() {

        int selectedRow = productTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a product to delete.",
                    "No Product Selected",
                    JOptionPane.WARNING_MESSAGE);

            return;
        }

        // Get product details
        int productId = (int) tableModel.getValueAt(selectedRow, 0);

        String productName = (String) tableModel.getValueAt(selectedRow, 1);

        // Ask for confirmation
        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete '" +
                        productName + "'?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            boolean deleted = productService.deleteProduct(productId);

            if (deleted) {

                JOptionPane.showMessageDialog(
                        this,
                        "Product deleted successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                loadProducts();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Product could not be deleted.",
                        "Deletion Failed",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to delete product: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Main method for standalone testing
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            ProductManagementFrame frame = new ProductManagementFrame();

            frame.setVisible(true);
        });
    }
}
