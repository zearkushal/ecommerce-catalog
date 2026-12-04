
package com.ecommerce.ui;

import com.ecommerce.service.AdminService;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public LoginFrame() {

        setTitle("E-Commerce Product Catalog");
        setSize(450, 390);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main panel
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Welcome heading
        JLabel heading = new JLabel(
                "Welcome",
                SwingConstants.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 24));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(heading, gbc);

        // Customer Catalog button
        JButton customerButton =
                new JButton("Browse Customer Catalog");

        customerButton.setFont(new Font("Arial", Font.BOLD, 15));

        gbc.gridy = 1;
        panel.add(customerButton, gbc);

        customerButton.addActionListener(e -> {
            CustomerCatalogFrame customerFrame =
                    new CustomerCatalogFrame();

            customerFrame.setVisible(true);
        });

        // Admin login heading
        JLabel adminHeading = new JLabel(
                "Administrator Login",
                SwingConstants.CENTER);

        adminHeading.setFont(new Font("Arial", Font.BOLD, 18));

        gbc.gridy = 2;
        panel.add(adminHeading, gbc);

        // Username label
        gbc.gridwidth = 1;
        gbc.gridy = 3;
        gbc.gridx = 0;
        panel.add(new JLabel("Username:"), gbc);

        // Username field
        usernameField = new JTextField(18);
        gbc.gridx = 1;
        panel.add(usernameField, gbc);

        // Password label
        gbc.gridy = 4;
        gbc.gridx = 0;
        panel.add(new JLabel("Password:"), gbc);

        // Password field
        passwordField = new JPasswordField(18);
        gbc.gridx = 1;
        panel.add(passwordField, gbc);

        // Login button
        loginButton = new JButton("Admin Login");

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        panel.add(loginButton, gbc);

        loginButton.addActionListener(e -> loginAdmin());

        add(panel);
    }

    private void loginAdmin() {

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter both username and password.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            AdminService adminService = new AdminService();

            boolean authenticated =
                    adminService.authenticateAdmin(username, password);

            if (authenticated) {

                JOptionPane.showMessageDialog(
                        this,
                        "Login successful!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                AdminDashboard dashboard = new AdminDashboard();
                dashboard.setVisible(true);

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid username or password.",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Database connection error: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);

        } finally {
            passwordField.setText("");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            LoginFrame frame = new LoginFrame();
            frame.setVisible(true);
        });
    }
}
