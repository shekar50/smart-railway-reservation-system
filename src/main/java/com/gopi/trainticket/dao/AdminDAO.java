package com.gopi.trainticket.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.gopi.trainticket.util.DBConnection;

public class AdminDAO {

    public boolean loginAdmin(
            String username,
            String password) {

        String query =
                "SELECT * FROM admins WHERE username = ? AND password = ?";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement ps =
                        connection.prepareStatement(query)
        ) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}