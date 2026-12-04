package com.ecommerce.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AdminServiceTest {

    private final AdminService adminService = new AdminService();

    @Test
    void shouldRejectEmptyUsernameDuringLogin() {

        assertThrows(
                IllegalArgumentException.class,
                () -> adminService.authenticateAdmin("", "Password123"));
    }

    @Test
    void shouldRejectEmptyPasswordDuringLogin() {

        assertThrows(
                IllegalArgumentException.class,
                () -> adminService.authenticateAdmin("admin", ""));
    }

    @Test
    void shouldRejectEmptyUsernameDuringRegistration() {

        assertThrows(
                IllegalArgumentException.class,
                () -> adminService.createAdmin("", "Password123"));
    }

    @Test
    void shouldRejectShortPasswordDuringRegistration() {

        assertThrows(
                IllegalArgumentException.class,
                () -> adminService.createAdmin("test_admin", "1234567"));
    }

    @Test
    void shouldRejectNullUsernameDuringLogin() {

        assertThrows(
                IllegalArgumentException.class,
                () -> adminService.authenticateAdmin(null, "Password123"));
    }

    @Test
    void shouldRejectNullPasswordDuringLogin() {

        assertThrows(
                IllegalArgumentException.class,
                () -> adminService.authenticateAdmin("admin", null));
    }

    @Test
    void shouldRejectNullUsernameDuringRegistration() {

        assertThrows(
                IllegalArgumentException.class,
                () -> adminService.createAdmin(null, "Password123"));
    }

    @Test
    void shouldRejectNullPasswordDuringRegistration() {

        assertThrows(
                IllegalArgumentException.class,
                () -> adminService.createAdmin("test_admin", null));
    }
}