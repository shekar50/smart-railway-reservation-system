package com.gopi.trainticket.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.gopi.trainticket.model.User;
import com.gopi.trainticket.util.DBConnection;
import com.gopi.trainticket.util.PasswordUtil;

public class UserDAO {

    public boolean registerUser(User user) {

        String query =
                "INSERT INTO users(full_name, email, password) VALUES (?, ?, ?)";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(query)
        ) {

            
            ps.setString(1, user.getFullName());
            ps.setString(2, user.getEmail());
            String hashedPassword =
        PasswordUtil.hashPassword(
                user.getPassword()
        );

ps.setString(3, hashedPassword);
            


            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public int loginUser(String email, String password) {

        String query =
                "SELECT user_id FROM users WHERE email = ? AND password = ?";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(query)
        ) {

            String hashedPassword =
        PasswordUtil.hashPassword(password);
            ps.setString(1, email);
            ps.setString(2, hashedPassword);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("user_id");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }
    public int getTotalUsers() {

    String query =
            "SELECT COUNT(*) AS total FROM users";

    try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps =
                    connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery()
    ) {

        if (rs.next()) {
            return rs.getInt("total");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return 0;
}
}