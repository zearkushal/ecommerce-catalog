
package com.ecommerce.ui;

import com.ecommerce.model.Category;
import com.ecommerce.model.Product;
import com.ecommerce.model.ProductImage;
import com.ecommerce.search.BM25Search;
import com.ecommerce.service.CategoryService;
import com.ecommerce.service.ProductImageService;
import com.ecommerce.service.ProductService;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerCatalogFrame extends JFrame {

    private final ProductService productService = new ProductService();
    private final ProductImageService imageService = new ProductImageService();
    private final CategoryService categoryService = new CategoryService();
    private final BM25Search bm25Search = new BM25Search();

    private static final int PRODUCTS_PER_PAGE = 9;

    private JPanel productPanel;
    private JPanel pageButtonsPanel;

    private JComboBox<String> categoryCombo;
    private JTextField searchField;

    private JLabel pageInfoLabel;

    private JButton previousButton;
    private JButton nextButton;

    private List<Category> categories = new ArrayList<>();

    private int currentPage = 1;

    // Prevent category refresh from triggering unnecessary product loading
    private boolean updatingCategories = false;
    private LoginFrame adminLoginFrame;

    public CustomerCatalogFrame() {

        setTitle("E-Commerce Product Catalog");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        // Heading
        JLabel heading = new JLabel(
                "Welcome to Our Product Catalog",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 26));

        // Top section
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.add(heading, BorderLayout.NORTH);

        // Toolbar
        JPanel toolbar = new JPanel(new BorderLayout(10, 10));

        // Search field
        searchField = new JTextField();
        searchField.setFont(new Font("Arial", Font.PLAIN, 15));
        searchField.setToolTipText("Search products...");

        JButton searchButton = new JButton("Search");

        searchButton.addActionListener(e -> {
            currentPage = 1;
            loadProducts();
        });

        searchField.addActionListener(e -> {
            currentPage = 1;
            loadProducts();
        });

        JPanel searchPanel = new JPanel(new BorderLayout(5, 5));
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchButton, BorderLayout.EAST);

        // Category dropdown
        categoryCombo = new JComboBox<>();
        categoryCombo.addItem("All Categories");

        JPanel categoryPanel = new JPanel(new BorderLayout(5, 5));
        categoryPanel.add(new JLabel("Category:"), BorderLayout.WEST);
        categoryPanel.add(categoryCombo, BorderLayout.CENTER);

        // Refresh button
        JButton refreshButton = new JButton("Refresh Catalog");

        refreshButton.addActionListener(e -> refreshCatalog());

        // Admin login button
        JButton adminLoginButton = new JButton("Admin Login");

        adminLoginButton.addActionListener(e -> {
            // Reuse the login window if it is already open.
            if (adminLoginFrame == null || !adminLoginFrame.isDisplayable()) {
                adminLoginFrame = new LoginFrame(this);
            }

            adminLoginFrame.setVisible(true);
            adminLoginFrame.setState(JFrame.NORMAL);
            adminLoginFrame.toFront();
            adminLoginFrame.requestFocus();
        });

        // Toolbar right section
        JPanel toolbarRight = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 8, 0)
        );

        toolbarRight.add(categoryPanel);
        toolbarRight.add(refreshButton);
        toolbarRight.add(adminLoginButton);

        toolbar.add(searchPanel, BorderLayout.CENTER);
        toolbar.add(toolbarRight, BorderLayout.EAST);

        topPanel.add(toolbar, BorderLayout.SOUTH);
        mainPanel.add(topPanel, BorderLayout.NORTH);

        // Load categories
        loadCategories();

        // Category selection listener
        categoryCombo.addActionListener(e -> {
            if (!updatingCategories) {
                currentPage = 1;
                loadProducts();
            }
        });

        // Product display panel
        productPanel = new JPanel(new GridLayout(0, 3, 15, 15));

        productPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JScrollPane scrollPane = new JScrollPane(productPanel);

        scrollPane.getVerticalScrollBar().setUnitIncrement(25);
        scrollPane.getVerticalScrollBar().setBlockIncrement(100);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Pagination panel
        JPanel paginationPanel = new JPanel(new BorderLayout(10, 5));

        pageInfoLabel = new JLabel("Showing 0 products");
        paginationPanel.add(pageInfoLabel, BorderLayout.WEST);

        JPanel navigationPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 5, 5)
        );

        previousButton = new JButton("Previous");
        nextButton = new JButton("Next");

        pageButtonsPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 5, 0)
        );

        previousButton.addActionListener(e -> {
            if (currentPage > 1) {
                currentPage--;
                loadProducts();
            }
        });

        nextButton.addActionListener(e -> {
            currentPage++;
            loadProducts();
        });

        navigationPanel.add(previousButton);
        navigationPanel.add(pageButtonsPanel);
        navigationPanel.add(nextButton);

        paginationPanel.add(navigationPanel, BorderLayout.CENTER);
        mainPanel.add(paginationPanel, BorderLayout.SOUTH);

        add(mainPanel);

        loadProducts();
    }

    // Load or refresh categories
    // Reload categories and products after admin-side changes.
    public void refreshCatalog() {
        currentPage = 1;
        loadCategories();
        loadProducts();
    }

    private void loadCategories() {

        String previousSelection =
                (String) categoryCombo.getSelectedItem();

        updatingCategories = true;

        try {

            categories = categoryService.getAllCategories();

            categoryCombo.removeAllItems();
            categoryCombo.addItem("All Categories");

            for (Category category : categories) {
                categoryCombo.addItem(category.getCategoryName());
            }

            // Restore previous selection if it still exists
            if (previousSelection != null) {
                categoryCombo.setSelectedItem(previousSelection);
            }

        } catch (SQLException e) {

            categories = new ArrayList<>();

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load categories: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );

        } finally {
            updatingCategories = false;
        }
    }

    // Load, search, filter and display products
    private void loadProducts() {

        productPanel.removeAll();

        try {

            List<Product> products = productService.getAllProducts();

            // Apply category filter first
            String selectedCategory =
                    (String) categoryCombo.getSelectedItem();

            if (selectedCategory != null &&
                    !selectedCategory.equals("All Categories")) {

                int selectedCategoryId = -1;

                for (Category category : categories) {

                    if (category.getCategoryName().equals(selectedCategory)) {
                        selectedCategoryId = category.getCategoryId();
                        break;
                    }
                }

                final int categoryId = selectedCategoryId;

                products = products.stream()
                        .filter(product ->
                                product.getCategoryId() == categoryId)
                        .toList();
            }

            // Apply BM25 search ranking
            String searchText = searchField.getText().trim();

            if (!searchText.isEmpty()) {
                products = bm25Search.searchProducts(products, searchText);
            }

            // Calculate pagination
            int totalProducts = products.size();

            int totalPages = Math.max(
                    1,
                    (int) Math.ceil(
                            (double) totalProducts / PRODUCTS_PER_PAGE
                    )
            );

            if (currentPage > totalPages) {
                currentPage = totalPages;
            }

            int fromIndex = (currentPage - 1) * PRODUCTS_PER_PAGE;

            int toIndex = Math.min(
                    fromIndex + PRODUCTS_PER_PAGE,
                    totalProducts
            );

            List<Product> pageProducts =
                    products.subList(fromIndex, toIndex);

            // Display products
            for (Product product : pageProducts) {

                JPanel card = new JPanel(new BorderLayout(5, 5));

                card.setBorder(
                        BorderFactory.createLineBorder(Color.LIGHT_GRAY)
                );

                card.setPreferredSize(new Dimension(250, 300));

                JLabel imageLabel = new JLabel(
                        "No Image Available",
                        SwingConstants.CENTER
                );

                // Load product image
                try {

                    List<ProductImage> images =
                            imageService.getImagesByProductId(
                                    product.getProductId()
                            );

                    if (!images.isEmpty()) {

                        ProductImage selectedImage = images.get(0);

                        for (ProductImage image : images) {

                            if (image.isPrimaryImage()) {
                                selectedImage = image;
                                break;
                            }
                        }

                        File imageFile = new File(
                                selectedImage.getImagePath()
                        );

                        if (imageFile.exists()) {

                            ImageIcon icon = new ImageIcon(
                                    selectedImage.getImagePath()
                            );

                            Image scaledImage = icon.getImage()
                                    .getScaledInstance(
                                            200,
                                            150,
                                            Image.SCALE_SMOOTH
                                    );

                            imageLabel.setText("");
                            imageLabel.setIcon(new ImageIcon(scaledImage));
                        }
                    }

                } catch (SQLException e) {
                    imageLabel.setText("Image unavailable");
                }

                // Product name
                JLabel nameLabel = new JLabel(
                        product.getProductName(),
                        SwingConstants.CENTER
                );

                nameLabel.setFont(
                        new Font("Arial", Font.BOLD, 16)
                );

                // Product price
                JLabel priceLabel = new JLabel(
                        "Price: Rs. " + product.getPrice(),
                        SwingConstants.CENTER
                );

                // Product stock
                JLabel stockLabel = new JLabel(
                        product.getStockQuantity() > 0
                                ? "In Stock: " + product.getStockQuantity()
                                : "Out of Stock",
                        SwingConstants.CENTER
                );

                JPanel detailsPanel = new JPanel(
                        new GridLayout(3, 1, 5, 5)
                );

                detailsPanel.add(nameLabel);
                detailsPanel.add(priceLabel);
                detailsPanel.add(stockLabel);

                // View details button
                JButton viewDetailsButton = new JButton("View Details");

                viewDetailsButton.addActionListener(e ->
                        showProductDetails(product)
                );

                JPanel cardBottomPanel = new JPanel(
                        new BorderLayout(5, 5)
                );

                cardBottomPanel.add(detailsPanel, BorderLayout.CENTER);
                cardBottomPanel.add(viewDetailsButton, BorderLayout.SOUTH);

                card.add(imageLabel, BorderLayout.CENTER);
                card.add(cardBottomPanel, BorderLayout.SOUTH);

                productPanel.add(card);
            }

            updatePagination(totalProducts, totalPages);

            productPanel.revalidate();
            productPanel.repaint();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load products: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Display detailed product information
    private void showProductDetails(Product product) {

        JDialog detailsDialog = new JDialog(
                this,
                "Product Details",
                true
        );

        detailsDialog.setSize(750, 450);
        detailsDialog.setLocationRelativeTo(this);
        detailsDialog.setLayout(new BorderLayout(15, 15));

        // Product image
        JLabel imageLabel = new JLabel(
                "No Image Available",
                SwingConstants.CENTER
        );

        imageLabel.setPreferredSize(new Dimension(320, 300));

        try {

            List<ProductImage> images =
                    imageService.getImagesByProductId(
                            product.getProductId()
                    );

            if (!images.isEmpty()) {

                ProductImage selectedImage = images.get(0);

                for (ProductImage image : images) {

                    if (image.isPrimaryImage()) {
                        selectedImage = image;
                        break;
                    }
                }

                File imageFile = new File(
                        selectedImage.getImagePath()
                );

                if (imageFile.exists()) {

                    ImageIcon icon = new ImageIcon(
                            selectedImage.getImagePath()
                    );

                    Image scaledImage = icon.getImage()
                            .getScaledInstance(
                                    300,
                                    280,
                                    Image.SCALE_SMOOTH
                            );

                    imageLabel.setText("");
                    imageLabel.setIcon(new ImageIcon(scaledImage));
                }
            }

        } catch (SQLException e) {
            imageLabel.setText("Image unavailable");
        }

        JPanel imagePanel = new JPanel(new BorderLayout());

        imagePanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 5)
        );

        imagePanel.add(imageLabel, BorderLayout.CENTER);

        // Product information
        JPanel informationPanel = new JPanel(
                new BorderLayout(5, 10)
        );

        informationPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 5, 15, 15)
        );

        JLabel nameLabel = new JLabel(
                product.getProductName()
        );

        nameLabel.setFont(
                new Font("Arial", Font.BOLD, 22)
        );

        JLabel priceLabel = new JLabel(
                "Price: Rs. " + product.getPrice()
        );

        JLabel stockLabel = new JLabel(
                product.getStockQuantity() > 0
                        ? "Available Stock: " + product.getStockQuantity()
                        : "Out of Stock"
        );

        // Find category name
        String categoryName = "Uncategorized";

        for (Category category : categories) {

            if (category.getCategoryId() == product.getCategoryId()) {
                categoryName = category.getCategoryName();
                break;
            }
        }

        JLabel categoryLabel = new JLabel(
                "Category: " + categoryName
        );

        JLabel descriptionHeading = new JLabel("Description:");

        descriptionHeading.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        JTextArea descriptionArea = new JTextArea(
                product.getDescription() == null ||
                        product.getDescription().isBlank()
                        ? "No description available."
                        : product.getDescription()
        );

        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setEditable(false);

        descriptionArea.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        descriptionArea.setBackground(
                informationPanel.getBackground()
        );

        JScrollPane descriptionScrollPane =
                new JScrollPane(descriptionArea);

        descriptionScrollPane.setPreferredSize(
                new Dimension(350, 150)
        );

        JPanel informationContent = new JPanel(
                new GridLayout(0, 1, 8, 8)
        );

        informationContent.add(nameLabel);
        informationContent.add(priceLabel);
        informationContent.add(stockLabel);
        informationContent.add(categoryLabel);
        informationContent.add(descriptionHeading);

        informationPanel.add(
                informationContent,
                BorderLayout.NORTH
        );

        informationPanel.add(
                descriptionScrollPane,
                BorderLayout.CENTER
        );

        detailsDialog.add(imagePanel, BorderLayout.WEST);
        detailsDialog.add(informationPanel, BorderLayout.CENTER);

        detailsDialog.setVisible(true);
    }

    // Update pagination controls
    private void updatePagination(
            int totalProducts,
            int totalPages
    ) {

        pageInfoLabel.setText(
                totalProducts == 0
                        ? "Showing 0 products"
                        : "Showing "
                        + ((currentPage - 1) * PRODUCTS_PER_PAGE + 1)
                        + "–"
                        + Math.min(
                                currentPage * PRODUCTS_PER_PAGE,
                                totalProducts
                        )
                        + " of "
                        + totalProducts
                        + " products"
        );

        previousButton.setEnabled(currentPage > 1);
        nextButton.setEnabled(currentPage < totalPages);

        pageButtonsPanel.removeAll();

        for (int i = 1; i <= totalPages; i++) {

            final int pageNumber = i;

            JButton pageButton = new JButton(
                    String.valueOf(pageNumber)
            );

            if (pageNumber == currentPage) {
                pageButton.setEnabled(false);
            }

            pageButton.addActionListener(e -> {
                currentPage = pageNumber;
                loadProducts();
            });

            pageButtonsPanel.add(pageButton);
        }

        pageButtonsPanel.revalidate();
        pageButtonsPanel.repaint();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            CustomerCatalogFrame frame =
                    new CustomerCatalogFrame();

            frame.setVisible(true);
        });
    }
}
