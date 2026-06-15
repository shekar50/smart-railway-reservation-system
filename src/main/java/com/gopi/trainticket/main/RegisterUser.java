package com.gopi.trainticket.main;

import com.gopi.trainticket.dao.UserDAO;
import com.gopi.trainticket.model.User;

public class RegisterUser {

    public static void main(String[] args) {

        User user = new User(
                "Gopi Sekhar",
                "gopi21@gmail.com",
                "123456"
        );

        UserDAO userDAO = new UserDAO();

        boolean result = userDAO.registerUser(user);

        if (result) {
            System.out.println("User Registered Successfully!");
        } else {
            System.out.println("Registration Failed!");
        }
    }
}