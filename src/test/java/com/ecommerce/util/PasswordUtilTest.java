package com.ecommerce.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordUtilTest {

    @Test
    void shouldGeneratePasswordHash() {

        String password = "MySecurePassword123";

        String hashedPassword = PasswordUtil.hashPassword(password);

        assertNotNull(hashedPassword);
        assertNotEquals(password, hashedPassword);
    }

    @Test
    void shouldVerifyCorrectPassword() {

        String password = "MySecurePassword123";

        String hashedPassword = PasswordUtil.hashPassword(password);

        assertTrue(
                PasswordUtil.checkPassword(password, hashedPassword));
    }

    @Test
    void shouldRejectIncorrectPassword() {

        String password = "MySecurePassword123";
        String wrongPassword = "WrongPassword456";

        String hashedPassword = PasswordUtil.hashPassword(password);

        assertFalse(
                PasswordUtil.checkPassword(wrongPassword, hashedPassword));
    }

    @Test
    void shouldGenerateDifferentHashesForSamePassword() {

        String password = "MySecurePassword123";

        String firstHash = PasswordUtil.hashPassword(password);
        String secondHash = PasswordUtil.hashPassword(password);

        assertNotEquals(firstHash, secondHash);

        assertTrue(PasswordUtil.checkPassword(password, firstHash));
        assertTrue(PasswordUtil.checkPassword(password, secondHash));
    }
}