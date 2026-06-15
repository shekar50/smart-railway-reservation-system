package com.gopi.trainticket.util;

public class SessionManager {

    private static int loggedInUserId = -1;

    public static void login(int userId) {
        loggedInUserId = userId;
    }

    public static void logout() {
        loggedInUserId = -1;
    }

    public static int getLoggedInUserId() {
        return loggedInUserId;
    }

    public static boolean isLoggedIn() {
        return loggedInUserId != -1;
    }
}