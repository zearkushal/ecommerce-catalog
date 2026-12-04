
package com.ecommerce.model;

import java.sql.Timestamp;

public class Admin {

    private int adminId;
    private String username;
    private String passwordHash;
    private Timestamp createdAt;

    // Default constructor
    public Admin() {
    }

    // Parameterized constructor
    public Admin(int adminId, String username,
                 String passwordHash, Timestamp createdAt) {

        this.adminId = adminId;
        this.username = username;
        this.passwordHash = passwordHash;
        this.createdAt = createdAt;
    }

    // Getters and setters
    public int getAdminId() {
        return adminId;
    }

    public void setAdminId(int adminId) {
        this.adminId = adminId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}
