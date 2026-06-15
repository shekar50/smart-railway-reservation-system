# Smart Railway Reservation System

## Overview

Smart Railway Reservation System is a Java-based console application built using JDBC, MySQL, and Maven. The system allows users to register, log in, search trains, book tickets, cancel tickets, and track bookings using PNR numbers. It also includes an admin module for train management and booking analytics.

## Features

### User Features

* User Registration
* Secure Login
* Password Hashing (SHA-256)
* Train Search
* Ticket Booking
* Ticket Cancellation
* PNR Search
* View My Bookings
* Logout

### Admin Features

* Admin Login
* Add Train
* Delete Train
* Update Train Seats
* View All Bookings
* Dashboard Statistics
* Admin Logout

### Advanced Features

* Waiting List System
* Automatic Waiting List Promotion
* Transaction Management
* Session Management
* Role-Based Access Control

## Tech Stack

* Java
* JDBC
* MySQL
* Maven

## Database Tables

* users
* trains
* bookings

## How to Run

1. Clone the repository
2. Create the MySQL database using database_schema.sql
3. Update database credentials in DBConnection.java
4. Run:

mvn clean compile

mvn exec:java -Dexec.mainClass="com.gopi.trainticket.main.RailwayApp"

## Author

GOPI SEKHAR TALLURI
