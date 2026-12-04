package com.ecommerce.util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {

    // Generate a secure password hash
    public static String hashPassword(String password) {

        return BCrypt.hashpw(password, BCrypt.gensalt(12));
    }

    // Verify a password against its stored hash
    public static boolean checkPassword(String password, String hashedPassword) {

        return BCrypt.checkpw(password, hashedPassword);
    }
}