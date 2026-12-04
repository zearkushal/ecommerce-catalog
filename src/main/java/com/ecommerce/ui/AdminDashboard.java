package com.ecommerce.ui;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    private CustomerCatalogFrame customerCatalogFrame;

    public AdminDashboard() {
        this(null);
    }

    public AdminDashboard(CustomerCatalogFrame customerCatalogFrame) {
        this.customerCatalogFrame = customerCatalogFrame;

        setTitle("E-Commerce Product Catalog - Admin Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(customerCatalogFrame);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JLabel heading = new JLabel(
                "E-Commerce Admin Dashboard",
                SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setBorder(BorderFactory.createEmptyBorder(25, 10, 25, 10));
        mainPanel.add(heading, BorderLayout.NORTH);

        JPanel navigationPanel = new JPanel(new GridLayout(4, 1, 15, 15));
        navigationPanel.setBorder(
                BorderFactory.createEmptyBorder(40, 250, 40, 250));

        JButton productsButton = new JButton("Manage Products");
        productsButton.addActionListener(e -> {
            ProductManagementFrame productFrame =
                    new ProductManagementFrame();
            productFrame.setVisible(true);
        });

        JButton categoriesButton = new JButton("Manage Categories");
        categoriesButton.addActionListener(e -> {
            CategoryManagementFrame categoryFrame =
                    new CategoryManagementFrame();
            categoryFrame.setVisible(true);
        });

        JButton customerCatalogButton =
                new JButton("Open Customer Catalog");
        customerCatalogButton.addActionListener(e -> returnToCustomerCatalog());

        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(e -> returnToCustomerCatalog());

        productsButton.setFont(new Font("Arial", Font.BOLD, 16));
        categoriesButton.setFont(new Font("Arial", Font.BOLD, 16));
        customerCatalogButton.setFont(new Font("Arial", Font.BOLD, 16));
        logoutButton.setFont(new Font("Arial", Font.BOLD, 16));

        navigationPanel.add(productsButton);
        navigationPanel.add(categoriesButton);
        navigationPanel.add(customerCatalogButton);
        navigationPanel.add(logoutButton);

        mainPanel.add(navigationPanel, BorderLayout.CENTER);
        add(mainPanel);
    }

    // Reuse the original customer catalog instead of creating another window.
    private void returnToCustomerCatalog() {
        if (customerCatalogFrame == null || !customerCatalogFrame.isDisplayable()) {
            customerCatalogFrame = new CustomerCatalogFrame();
        }

        customerCatalogFrame.refreshCatalog();
        customerCatalogFrame.setVisible(true);
        customerCatalogFrame.setState(JFrame.NORMAL);
        customerCatalogFrame.toFront();
        customerCatalogFrame.requestFocus();

        dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AdminDashboard dashboard = new AdminDashboard();
            dashboard.setVisible(true);
        });
    }
}
