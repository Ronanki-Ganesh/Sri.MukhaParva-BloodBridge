CREATE DATABASE srimukhaparva;

USE srimukhaparva;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    blood_group VARCHAR(10) NOT NULL
);
