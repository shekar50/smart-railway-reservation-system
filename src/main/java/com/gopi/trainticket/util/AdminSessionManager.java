package com.gopi.trainticket.util;

public class AdminSessionManager {

    private static boolean adminLoggedIn = false;

    public static void login() {
        adminLoggedIn = true;
    }

    public static void logout() {
        adminLoggedIn = false;
    }

    public static boolean isLoggedIn() {
        return adminLoggedIn;
    }
}