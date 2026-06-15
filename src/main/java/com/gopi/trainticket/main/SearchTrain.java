package com.gopi.trainticket.main;

import com.gopi.trainticket.dao.TrainDAO;

public class SearchTrain {

    public static void main(String[] args) {

        TrainDAO trainDAO = new TrainDAO();

        trainDAO.searchTrain(
                "Hyderabad",
                "Vijayawada"
        );
    }
}