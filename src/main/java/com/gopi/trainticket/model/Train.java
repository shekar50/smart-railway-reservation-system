package com.gopi.trainticket.model;

public class Train {

    private int trainId;
    private String trainName;
    private String sourceStation;
    private String destinationStation;
    private int totalSeats;
    private int availableSeats;

    public Train(int trainId, String trainName,
                 String sourceStation,
                 String destinationStation,
                 int totalSeats,
                 int availableSeats) {

        this.trainId = trainId;
        this.trainName = trainName;
        this.sourceStation = sourceStation;
        this.destinationStation = destinationStation;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
    }

    public int getTrainId() {
        return trainId;
    }

    public String getTrainName() {
        return trainName;
    }

    public String getSourceStation() {
        return sourceStation;
    }

    public String getDestinationStation() {
        return destinationStation;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }
}