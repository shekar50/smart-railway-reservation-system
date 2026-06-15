package com.gopi.trainticket.main;

import com.gopi.trainticket.dao.TrainDAO;

public class ViewTrains {

    public static void main(String[] args) {

        TrainDAO trainDAO = new TrainDAO();

        trainDAO.viewAllTrains();
    }
}