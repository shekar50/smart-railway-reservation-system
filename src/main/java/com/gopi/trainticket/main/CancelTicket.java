package com.gopi.trainticket.main;

import com.gopi.trainticket.dao.BookingDAO;

public class CancelTicket {

    public static void main(String[] args) {

        BookingDAO bookingDAO =
                new BookingDAO();

        boolean success =
                bookingDAO.cancelBooking(1);

        if (success) {
            System.out.println("Ticket Cancelled Successfully!");
        } else {
            System.out.println("Cancellation Failed!");
        }
    }
}