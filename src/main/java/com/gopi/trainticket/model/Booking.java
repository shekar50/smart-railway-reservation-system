package com.gopi.trainticket.model;

public class Booking {
private String pnr;
    private int userId;
    private int trainId;
    private int seatsBooked;
    private String bookingStatus;

    public Booking(int userId, int trainId, int seatsBooked) {
        this.userId = userId;
        this.trainId = trainId;
        this.seatsBooked = seatsBooked;
    }
public String getPnr() {
    return pnr;
}

public void setPnr(String pnr) {
    this.pnr = pnr;
}
    public int getUserId() {
        return userId;
    }

    public int getTrainId() {
        return trainId;
    }

    public int getSeatsBooked() {
        return seatsBooked;
    }
    public String getBookingStatus() {
    return bookingStatus;
}
public void setBookingStatus(String bookingStatus) {
    this.bookingStatus = bookingStatus;
}
}
