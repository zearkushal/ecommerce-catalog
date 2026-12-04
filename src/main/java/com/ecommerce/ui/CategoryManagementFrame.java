
package com.ecommerce.ui;

import com.ecommerce.model.Category;
import com.ecommerce.service.CategoryService;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CategoryManagementFrame extends JFrame {

    private JTable categoryTable;
    private DefaultTableModel tableModel;
    private CategoryService categoryService = new CategoryService();

    public CategoryManagementFrame() {

        setTitle("Category Management");
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Heading
        JLabel heading = new JLabel(
                "Category Management",
                SwingConstants.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 24));
        mainPanel.add(heading, BorderLayout.NORTH);

        // Table columns
        String[] columns = {
                "Category ID",
                "Category Name",
                "Description"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        categoryTable = new JTable(tableModel);
        categoryTable.setRowHeight(25);
        categoryTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(categoryTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 15, 10));

        JButton addButton = new JButton("Add Category");
        addButton.addActionListener(e -> addCategory());
        JButton updateButton = new JButton("Update Category");
        updateButton.addActionListener(e -> updateCategory());
        JButton deleteButton = new JButton("Delete Category");
        deleteButton.addActionListener(e -> deleteCategory());
        JButton refreshButton = new JButton("Refresh");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        // Load categories when the window opens
        loadCategories();

        // Refresh button functionality
        refreshButton.addActionListener(e -> loadCategories());
    }

    private void loadCategories() {

        try {
            // Clear existing table rows
            tableModel.setRowCount(0);

            // Retrieve categories from database
            List<Category> categories = categoryService.getAllCategories();

            // Add categories to table
            for (Category category : categories) {

                Object[] row = {
                        category.getCategoryId(),
                        category.getCategoryName(),
                        category.getDescription()
                };

                tableModel.addRow(row);
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load categories: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addCategory() {

        // Input fields
        JTextField nameField = new JTextField(20);
        JTextField descriptionField = new JTextField(20);

        // Form panel
        JPanel panel = new JPanel(new GridLayout(2, 2, 8, 8));

        panel.add(new JLabel("Category Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Description:"));
        panel.add(descriptionField);

        // Display form
        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Add New Category",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            // Create category object
            Category category = new Category();

            category.setCategoryName(nameField.getText().trim());
            category.setDescription(descriptionField.getText().trim());

            // Save category
            int categoryId = categoryService.addCategory(category);

            if (categoryId > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Category added successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                // Refresh table
                loadCategories();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Category could not be added.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to add category: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateCategory() {

        // Check whether a category is selected
        int selectedRow = categoryTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a category to update.",
                    "No Category Selected",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {

            // Get selected category ID
            int categoryId = (int) tableModel.getValueAt(selectedRow, 0);

            // Retrieve existing category
            Category category = categoryService.getCategoryById(categoryId);

            if (category == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Category not found.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                loadCategories();
                return;
            }

            // Create fields with existing values
            JTextField nameField = new JTextField(category.getCategoryName());

            JTextField descriptionField = new JTextField(category.getDescription());

            // Form panel
            JPanel panel = new JPanel(new GridLayout(2, 2, 8, 8));

            panel.add(new JLabel("Category Name:"));
            panel.add(nameField);

            panel.add(new JLabel("Description:"));
            panel.add(descriptionField);

            // Display form
            int result = JOptionPane.showConfirmDialog(
                    this,
                    panel,
                    "Update Category",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);

            if (result != JOptionPane.OK_OPTION) {
                return;
            }

            // Update category values
            category.setCategoryName(nameField.getText().trim());
            category.setDescription(descriptionField.getText().trim());

            // Save changes
            boolean updated = categoryService.updateCategory(category);

            if (updated) {

                JOptionPane.showMessageDialog(
                        this,
                        "Category updated successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                loadCategories();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Category could not be updated.",
                        "Update Failed",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to update category: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteCategory() {

        int selectedRow = categoryTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a category to delete.");
            return;
        }

        int categoryId = (int) tableModel.getValueAt(selectedRow, 0);

        String categoryName = (String) tableModel.getValueAt(selectedRow, 1);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete " + categoryName + "?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {

            try {

                boolean deleted = categoryService.deleteCategory(categoryId);

                if (deleted) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Category deleted successfully.");
                    loadCategories();
                } else {
                    JOptionPane.showMessageDialog(
                            this,
                            "Category could not be deleted.");
                }

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(
                        this,
                        "Error deleting category: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CategoryManagementFrame frame = new CategoryManagementFrame();

            frame.setVisible(true);
        });
    }
}
