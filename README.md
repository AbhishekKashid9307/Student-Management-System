# Student Management System

A professional console-based Java application for managing student records and academic results using MySQL.

## Author
- Name: Abhishek Kashid

## Project Overview
This project is a Student Management System designed to help administrators manage student information efficiently. It provides features such as student registration, record viewing, searching, updating, deletion, and result generation through a simple console interface.

## Features
- Secure admin login
- Add new student records
- View all students
- Search a student by ID
- Update student marks
- Delete student records
- Generate result with total, percentage, and grade

## Technologies Used
- Java
- JDBC
- MySQL Database
- Console-based user interface

## Project Structure
- src/com/dao/StudentDAO.java - Contains database operations and business logic
- src/com/db/DBConnection.java - Handles MySQL database connection
- src/com/model/Student.java - Student model class
- src/com/test/Tester.java - Main application entry point

## Database Setup
Make sure MySQL is installed and running. Create a database named studentdb and set up the required tables.

Example SQL:

```sql
CREATE DATABASE studentdb;

USE studentdb;

CREATE TABLE admin (
    username VARCHAR(50),
    password VARCHAR(50)
);

CREATE TABLE student (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    java_marks INT,
    python_marks INT,
    dbms_marks INT
);
```

## How to Run
1. Install Java JDK and MySQL.
2. Create the database and tables as shown above.
3. Update the database credentials in DBConnection.java if needed.
4. Compile and run the project from your IDE or terminal.

## Purpose
This project demonstrates the practical use of Java, JDBC, and SQL for building a simple yet effective student management application.
