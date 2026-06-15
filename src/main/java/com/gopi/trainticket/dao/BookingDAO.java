package com.gopi.trainticket.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.gopi.trainticket.model.Booking;
import com.gopi.trainticket.util.DBConnection;

public class BookingDAO {

    public boolean bookTicket(Booking booking) {

        String checkSeats
                = "SELECT available_seats FROM trains WHERE train_id = ?";

        String insertBooking =
        "INSERT INTO bookings(user_id, train_id, seats_booked, pnr, booking_status) VALUES (?, ?, ?, ?, ?)";
        String updateSeats
                = "UPDATE trains SET available_seats = available_seats - ? WHERE train_id = ?";

        try (Connection connection = DBConnection.getConnection()) {

            connection.setAutoCommit(false);

            PreparedStatement checkStmt
                    = connection.prepareStatement(checkSeats);

            checkStmt.setInt(1, booking.getTrainId());

            ResultSet rs = checkStmt.executeQuery();

String status = "WAITING";

if (rs.next()) {

    int availableSeats =
            rs.getInt("available_seats");

    if (availableSeats >= booking.getSeatsBooked()) {

        status = "CONFIRMED";
    }
}

            String pnr = "PNR" + System.currentTimeMillis();
            booking.setPnr(pnr);

            PreparedStatement insertStmt
                    = connection.prepareStatement(insertBooking);

           insertStmt.setInt(1, booking.getUserId());
insertStmt.setInt(2, booking.getTrainId());
insertStmt.setInt(3, booking.getSeatsBooked());
insertStmt.setString(4, booking.getPnr());
insertStmt.setString(5, status);

            insertStmt.executeUpdate();

            if ("CONFIRMED".equals(status)) {

    PreparedStatement updateStmt =
            connection.prepareStatement(updateSeats);

    updateStmt.setInt(1, booking.getSeatsBooked());
    updateStmt.setInt(2, booking.getTrainId());

    updateStmt.executeUpdate();
}

          System.out.println(
        "Generated PNR: " + booking.getPnr()
);

connection.commit();

return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public void viewBookingsByUser(int userId) {

        String query =
        "SELECT b.booking_id, " +
        "b.pnr, " +
        "t.train_name, " +
        "b.seats_booked, " +
        "b.booking_status " +
        "FROM bookings b " +
        "JOIN trains t " +
        "ON b.train_id = t.train_id " +
        "WHERE b.user_id = ?";

        try (
                Connection connection = DBConnection.getConnection(); PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
        "Booking ID: "
        + rs.getInt("booking_id")
        + " | PNR: "
        + rs.getString("pnr")
        + " | Train: "
        + rs.getString("train_name")
        + " | Seats: "
        + rs.getInt("seats_booked")
        + " | Status: "
        + rs.getString("booking_status")
);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean cancelBooking(int bookingId) {

        String getBooking
               = "SELECT train_id, seats_booked, booking_status FROM bookings WHERE booking_id = ?";

        String deleteBooking
                = "DELETE FROM bookings WHERE booking_id = ?";

        String restoreSeats
                = "UPDATE trains SET available_seats = available_seats + ? WHERE train_id = ?";
String getWaitingTicket =
        "SELECT booking_id " +
        "FROM bookings " +
        "WHERE train_id = ? " +
        "AND booking_status = 'WAITING' " +
        "ORDER BY booking_id ASC LIMIT 1";

String promoteTicket =
        "UPDATE bookings " +
        "SET booking_status = 'CONFIRMED' " +
        "WHERE booking_id = ?";
        try (Connection connection = DBConnection.getConnection()) {

            connection.setAutoCommit(false);

            PreparedStatement getStmt
                    = connection.prepareStatement(getBooking);

            getStmt.setInt(1, bookingId);

            ResultSet rs = getStmt.executeQuery();

            if (!rs.next()) {
                System.out.println("Booking not found!");
                return false;
            }

            int trainId = rs.getInt("train_id");
            int seatsBooked = rs.getInt("seats_booked");
String bookingStatus =
        rs.getString("booking_status");
            PreparedStatement deleteStmt
                    = connection.prepareStatement(deleteBooking);

            deleteStmt.setInt(1, bookingId);

            deleteStmt.executeUpdate();

            if ("CONFIRMED".equals(bookingStatus)) {

    PreparedStatement updateStmt =
            connection.prepareStatement(restoreSeats);

    updateStmt.setInt(1, seatsBooked);
    updateStmt.setInt(2, trainId);

    updateStmt.executeUpdate();

    PreparedStatement waitingStmt =
            connection.prepareStatement(getWaitingTicket);

    waitingStmt.setInt(1, trainId);

    ResultSet waitingRs =
            waitingStmt.executeQuery();

    if (waitingRs.next()) {

        int waitingBookingId =
                waitingRs.getInt("booking_id");

        PreparedStatement promoteStmt =
                connection.prepareStatement(promoteTicket);

        promoteStmt.setInt(1, waitingBookingId);

        promoteStmt.executeUpdate();

        PreparedStatement reduceSeatStmt =
                connection.prepareStatement(
                        "UPDATE trains SET available_seats = available_seats - 1 WHERE train_id = ?"
                );

        reduceSeatStmt.setInt(1, trainId);

        reduceSeatStmt.executeUpdate();

        System.out.println(
                "Waiting Ticket Promoted!"
        );
    }
}

            connection.commit();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public void viewAllBookings() {

        String query
                = "SELECT b.booking_id, "
                + "b.pnr, "
                + "u.full_name, "
                + "t.train_name, "
                + "b.seats_booked "
                + "FROM bookings b "
                + "JOIN users u ON b.user_id = u.user_id "
                + "JOIN trains t ON b.train_id = t.train_id";

        try (
                Connection connection = DBConnection.getConnection(); PreparedStatement ps = connection.prepareStatement(query); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println(
        "Booking ID: " +
        rs.getInt("booking_id") +
        " | PNR: " +
        rs.getString("pnr") +
        " | Train: " +
        rs.getString("train_name") +
        " | Seats: " +
        rs.getInt("seats_booked") +
        " | Status: " +
        rs.getString("booking_status")
);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void searchByPNR(String pnr) {

        String query
                = "SELECT b.pnr, "
                + "u.full_name, "
                + "t.train_name, "
                + "b.seats_booked "
                + "FROM bookings b "
                + "JOIN users u ON b.user_id = u.user_id "
                + "JOIN trains t ON b.train_id = t.train_id "
                + "WHERE b.pnr = ?";

        try (
                Connection connection = DBConnection.getConnection(); PreparedStatement ps
                = connection.prepareStatement(query)) {

            ps.setString(1, pnr);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "PNR: "
                        + rs.getString("pnr")
                );

                System.out.println(
                        "Passenger: "
                        + rs.getString("full_name")
                );

                System.out.println(
                        "Train: "
                        + rs.getString("train_name")
                );

                System.out.println(
                        "Seats: "
                        + rs.getInt("seats_booked")
                );

            } else {

                System.out.println(
                        "PNR Not Found!"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getTotalBookings() {

        String query
                = "SELECT COUNT(*) AS total FROM bookings";

        try (
                Connection connection = DBConnection.getConnection(); PreparedStatement ps
                = connection.prepareStatement(query); ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt("total");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
}
