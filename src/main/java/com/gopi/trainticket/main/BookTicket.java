package com.gopi.trainticket.main;

import com.gopi.trainticket.dao.BookingDAO;
import com.gopi.trainticket.model.Booking;

public class BookTicket {

    public static void main(String[] args) {

        Booking booking =
                new Booking(1, 1, 2);

        BookingDAO bookingDAO =
                new BookingDAO();

        boolean success =
                bookingDAO.bookTicket(booking);

        if (success) {
            System.out.println("Ticket Booked Successfully!");
        } else {
            System.out.println("Ticket Booking Failed!");
        }
    }
}