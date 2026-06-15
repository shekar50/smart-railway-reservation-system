package com.gopi.trainticket.main;
import java.util.Scanner;

import com.gopi.trainticket.dao.AdminDAO;
import com.gopi.trainticket.dao.BookingDAO;
import com.gopi.trainticket.dao.TrainDAO;
import com.gopi.trainticket.dao.UserDAO;
import com.gopi.trainticket.model.Booking;
import com.gopi.trainticket.model.User;
import com.gopi.trainticket.util.AdminSessionManager;
import com.gopi.trainticket.util.SessionManager;

public class RailwayApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== TRAIN TICKET MANAGEMENT =====");
            System.out.println("1. Register User");
            System.out.println("2. Login User");
            System.out.println("3. View Trains");
            System.out.println("4. Search Train");
            System.out.println("5. Book Ticket");
            System.out.println("6. View My Bookings");
            System.out.println("7. Cancel Ticket");
            System.out.println("8. Logout");
System.out.println("9. Admin Panel");
System.out.println("10. Exit");
System.out.println("11. Search Ticket By PNR");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

    sc.nextLine();

    System.out.print("Full Name: ");
    String fullName = sc.nextLine();

   System.out.print("Email: ");
String registerEmail = sc.nextLine();

System.out.print("Password: ");
String registerPassword = sc.nextLine();

User user =
        new User(
                fullName,
                registerEmail,
                registerPassword
        
        );

    UserDAO registerDAO =
            new UserDAO();

    boolean registered =
            registerDAO.registerUser(user);

    if (registered) {

        System.out.println(
                "User Registered Successfully!"
        );

    } else {

        System.out.println(
                "Registration Failed!"
        );
    }

    break;
                case 2:

                    sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Password: ");
                    String password = sc.nextLine();

                    UserDAO userDAO = new UserDAO();

                    int loggedInUserId
                            = userDAO.loginUser(email, password);

                    if (loggedInUserId != -1) {

                        SessionManager.login(loggedInUserId);

                        System.out.println(
                                "Login Successful! User ID: "
                                + loggedInUserId
                        );

                    } else {

                        System.out.println(
                                "Invalid Email or Password!"
                        );
                    }

                    break;
                case 3:

                    TrainDAO trainDAO = new TrainDAO();

                    trainDAO.viewAllTrains();

                    break;

                case 4:

                    sc.nextLine();

                    System.out.print("Enter Source: ");
                    String source = sc.nextLine();

                    System.out.print("Enter Destination: ");
                    String destination = sc.nextLine();

                    TrainDAO searchDAO = new TrainDAO();

                    searchDAO.searchTrain(source, destination);

                    break;
                case 5:

                    if (!SessionManager.isLoggedIn()) {

                        System.out.println(
                                "Please login first!"
                        );

                        break;
                    }

                    int userId
                            = SessionManager.getLoggedInUserId();

                    System.out.print("Enter Train ID: ");
                    int trainId = sc.nextInt();

                    System.out.print("Enter Number of Seats: ");
                    int seats = sc.nextInt();

                    Booking booking
                            = new Booking(userId, trainId, seats);

                    BookingDAO bookingDAO
                            = new BookingDAO();

                    boolean booked
                            = bookingDAO.bookTicket(booking);

                    if (booked) {
                        System.out.println("Ticket Booked Successfully!");
                    } else {
                        System.out.println("Booking Failed!");
                    }

                    break;

                case 6:

                    if (!SessionManager.isLoggedIn()) {

                        System.out.println(
                                "Please login first!"
                        );

                        break;
                    }

                    BookingDAO viewBookingDAO
                            = new BookingDAO();

                    viewBookingDAO.viewBookingsByUser(
                            SessionManager.getLoggedInUserId()
                    );

                    break;

                case 7:

                    System.out.print("Enter Booking ID: ");
                    int bookingId = sc.nextInt();

                    BookingDAO cancelDAO
                            = new BookingDAO();

                    boolean cancelled
                            = cancelDAO.cancelBooking(bookingId);

                    if (cancelled) {
                        System.out.println("Ticket Cancelled Successfully!");
                    } else {
                        System.out.println("Cancellation Failed!");
                    }

                    break;

               case 8:

    SessionManager.logout();

    System.out.println(
            "Logged Out Successfully!"
    );

    break;
                case 9:
                  if (!AdminSessionManager.isLoggedIn()) {

    sc.nextLine();

    System.out.print("Admin Username: ");
    String adminUsername = sc.nextLine();

    System.out.print("Admin Password: ");
    String adminPassword = sc.nextLine();

    AdminDAO adminDAO = new AdminDAO();

    boolean adminLoggedIn =
            adminDAO.loginAdmin(
                    adminUsername,
                    adminPassword
            );

    if (!adminLoggedIn) {

        System.out.println(
                "Invalid Admin Credentials!"
        );

        break;
    }

    AdminSessionManager.login();

    System.out.println(
            "Admin Login Successful!"
    );
}

       System.out.println("\n===== ADMIN PANEL =====");
  System.out.println("1. Add Train");
System.out.println("2. Delete Train");
System.out.println("3. View All Bookings");
System.out.println("4. Update Train Seats");
System.out.println("5. Admin Logout");
System.out.println("6. Dashboard Statistics");

    System.out.print("Enter Choice: ");

    int adminChoice = sc.nextInt();

    switch (adminChoice) {

        case 1:

            sc.nextLine();

            System.out.print("Train Name: ");
            String trainName = sc.nextLine();

            System.out.print("Source: ");
            String sourceStation = sc.nextLine();

            System.out.print("Destination: ");
            String destinationStation = sc.nextLine();

            System.out.print("Total Seats: ");
            int totalSeats = sc.nextInt();

            TrainDAO addDAO = new TrainDAO();

            boolean added =
                    addDAO.addTrain(
                            trainName,
                            sourceStation,
                            destinationStation,
                            totalSeats
                    );

            System.out.println(
                    added
                    ? "Train Added Successfully!"
                    : "Failed to Add Train!"
            );

            break;

        case 2:

            System.out.print("Enter Train ID: ");
            int deleteTrainId = sc.nextInt();

            TrainDAO deleteDAO = new TrainDAO();

            boolean deleted =
                    deleteDAO.deleteTrain(deleteTrainId);

            System.out.println(
                    deleted
                    ? "Train Deleted Successfully!"
                    : "Train Not Found!"
            );

            break;

        case 3:

            BookingDAO adminBookingDAO =
                    new BookingDAO();

            adminBookingDAO.viewAllBookings();

            break;
        case 4:

    System.out.print("Enter Train ID: ");
    int updateTrainId = sc.nextInt();

    System.out.print("Enter New Seat Count: ");
    int newSeats = sc.nextInt();

    TrainDAO updateDAO =
            new TrainDAO();

    boolean updated =
            updateDAO.updateSeats(  
                    updateTrainId,
                    newSeats
            );

    System.out.println(
            updated
            ? "Seats Updated Successfully!"
            : "Train Not Found!"
    );

    break;
case 5:

    AdminSessionManager.logout();

    System.out.println(
            "Admin Logged Out Successfully!"
    );

    break;
    case 6:

    UserDAO dashboardUserDAO =
            new UserDAO();

    TrainDAO dashboardTrainDAO =
            new TrainDAO();

    BookingDAO dashboardBookingDAO =
            new BookingDAO();

    System.out.println(
            "\n===== DASHBOARD ====="
    );

    System.out.println(
            "Total Users      : "
            + dashboardUserDAO.getTotalUsers()
    );

    System.out.println(
            "Total Trains     : "
            + dashboardTrainDAO.getTotalTrains()
    );

    System.out.println(
            "Total Bookings   : "
            + dashboardBookingDAO.getTotalBookings()
    );

    System.out.println(
            "Available Seats  : "
            + dashboardTrainDAO.getTotalAvailableSeats()
    );

    break;
        default:

            System.out.println("Invalid Admin Choice");
    }
    break;
    case 10:

    System.out.println("Thank You!");

    sc.close();

    return;

case 11:

    sc.nextLine();

    System.out.print("Enter PNR: ");

    String pnr = sc.nextLine();

    BookingDAO pnrDAO =
            new BookingDAO();

    pnrDAO.searchByPNR(pnr);

    break;
  
default:
    System.out.println("Invalid Choice");
}
        }
    }
}