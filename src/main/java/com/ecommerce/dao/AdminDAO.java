
package com.ecommerce.dao;

import com.ecommerce.config.DatabaseConnection;
import com.ecommerce.model.Admin;
import com.ecommerce.util.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminDAO {

    // Find an admin using their username
    public Admin getAdminByUsername(String username)
            throws SQLException {

        String sql = """
                SELECT * FROM admins
                WHERE username = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    Admin admin = new Admin();

                    admin.setAdminId(resultSet.getInt("admin_id"));
                    admin.setUsername(resultSet.getString("username"));
                    admin.setPasswordHash(resultSet.getString("password_hash"));
                    admin.setCreatedAt(resultSet.getTimestamp("created_at"));

                    return admin;
                }
            }
        }

        return null;
    }

    // Create a new admin account
    public boolean createAdmin(String username, String password)
            throws SQLException {

        String sql = """
                INSERT INTO admins (username, password_hash)
                VALUES (?, ?)
                """;

        String hashedPassword = PasswordUtil.hashPassword(password);

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);
            statement.setString(2, hashedPassword);

            return statement.executeUpdate() > 0;
        }
    }

    // Authenticate an admin
    public boolean authenticateAdmin(String username, String password)
            throws SQLException {

        Admin admin = getAdminByUsername(username);

        if (admin == null) {
            return false;
        }

        return PasswordUtil.checkPassword(
                password,
                admin.getPasswordHash());
    }
}
