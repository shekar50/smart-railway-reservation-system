package com.gopi.trainticket.main;

import com.gopi.trainticket.dao.BookingDAO;

public class ViewBookings {

    public static void main(String[] args) {

        BookingDAO bookingDAO =
                new BookingDAO();

        bookingDAO.viewBookingsByUser(1);
    }
}