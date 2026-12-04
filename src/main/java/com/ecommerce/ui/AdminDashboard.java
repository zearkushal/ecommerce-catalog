
package com.ecommerce.ui;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    public AdminDashboard() {

        setTitle("E-Commerce Product Catalog - Admin Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        // Header
        JLabel heading = new JLabel(
                "E-Commerce Admin Dashboard",
                SwingConstants.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setBorder(BorderFactory.createEmptyBorder(25, 10, 25, 10));

        mainPanel.add(heading, BorderLayout.NORTH);

        // Navigation panel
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

        customerCatalogButton.addActionListener(e -> {
            CustomerCatalogFrame customerFrame =
                    new CustomerCatalogFrame();

            customerFrame.setVisible(true);
        });

        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(e -> {
            dispose();

            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });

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

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AdminDashboard dashboard = new AdminDashboard();
            dashboard.setVisible(true);
        });
    }
}
