package com.ecommerce.service;

import com.ecommerce.dao.AdminDAO;

import java.sql.SQLException;

public class AdminService {

    private final AdminDAO adminDAO;

    public AdminService() {
        this.adminDAO = new AdminDAO();
    }

    // Create a new admin account
    public boolean createAdmin(String username, String password) throws SQLException {

        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username is required.");
        }

        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters.");
        }

        return adminDAO.createAdmin(username, password);
    }

    // Authenticate admin login
    public boolean authenticateAdmin(String username, String password)
            throws SQLException {

        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username is required.");
        }

        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password is required.");
        }

        return adminDAO.authenticateAdmin(username, password);
    }
}