CREATE DATABASE railway_db;

USE railway_db;

CREATE TABLE users (
user_id INT PRIMARY KEY AUTO_INCREMENT,
full_name VARCHAR(100),
email VARCHAR(100) UNIQUE,
password VARCHAR(255)
);

CREATE TABLE trains (
train_id INT PRIMARY KEY AUTO_INCREMENT,
train_name VARCHAR(100),
source_station VARCHAR(100),
destination_station VARCHAR(100),
available_seats INT
);

CREATE TABLE bookings (
booking_id INT PRIMARY KEY AUTO_INCREMENT,
user_id INT,
train_id INT,
seats_booked INT,
booking_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
pnr VARCHAR(50),
booking_status VARCHAR(20),
FOREIGN KEY (user_id) REFERENCES users(user_id),
FOREIGN KEY (train_id) REFERENCES trains(train_id)
);
