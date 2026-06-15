package com.gopi.trainticket.main;

import com.gopi.trainticket.dao.UserDAO;

public class LoginUser {

    public static void main(String[] args) {

        String email = "gopi@gmail.com";
        String password = "123456";

        UserDAO userDAO = new UserDAO();

        int userId =
                userDAO.loginUser(email, password);

        if (userId != -1) {
            System.out.println(
                    "Login Successful! User ID: " + userId
            );
        } else {
            System.out.println(
                    "Invalid Email or Password!"
            );
        }
    }
}