package com.gopi.trainticket.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.gopi.trainticket.util.DBConnection;

public class TrainDAO {

    public void viewAllTrains() {

        String query = "SELECT * FROM trains";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(query);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                System.out.println(
                        rs.getInt("train_id") + " | " +
                        rs.getString("train_name") + " | " +
                        rs.getString("source_station") + " -> " +
                        rs.getString("destination_station") + " | Seats: " +
                        rs.getInt("available_seats")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void searchTrain(String source, String destination) {

    String query =
            "SELECT * FROM trains WHERE source_station = ? AND destination_station = ?";

    try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query)
    ) {

        ps.setString(1, source);
        ps.setString(2, destination);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println(
                    rs.getInt("train_id") + " | " +
                    rs.getString("train_name") + " | " +
                    rs.getString("source_station") + " -> " +
                    rs.getString("destination_station") + " | Seats: " +
                    rs.getInt("available_seats")
            );
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
public boolean addTrain(
        String trainName,
        String source,
        String destination,
        int seats) {

    String query =
            "INSERT INTO trains(train_name, source_station, destination_station, total_seats, available_seats) VALUES (?, ?, ?, ?, ?)";

    try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(query)
    ) {

        ps.setString(1, trainName);
        ps.setString(2, source);
        ps.setString(3, destination);
        ps.setInt(4, seats);
        ps.setInt(5, seats);

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
    }

    return false;
}
public boolean deleteTrain(int trainId) {

    String query =
            "DELETE FROM trains WHERE train_id = ?";

    try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps =
                    connection.prepareStatement(query)
    ) {

        ps.setInt(1, trainId);

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
    }

    return false;
}
public boolean updateSeats(
        int trainId,
        int seats) {

    String query =
            "UPDATE trains " +
            "SET total_seats = ?, available_seats = ? " +
            "WHERE train_id = ?";

    try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps =
                    connection.prepareStatement(query)
    ) {

        ps.setInt(1, seats);
        ps.setInt(2, seats);
        ps.setInt(3, trainId);

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
    }

    return false;
}
public int getTotalTrains() {

    String query =
            "SELECT COUNT(*) AS total FROM trains";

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
public int getTotalAvailableSeats() {

    String query =
            "SELECT SUM(available_seats) AS total FROM trains";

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