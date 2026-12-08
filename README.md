
# BizVoyage - Hotel Management System

## Project Description

BizVoyage is a Java desktop application developed to manage hotel information.

The application allows users to:
- View hotel records.
- Add new hotels.
- Update existing hotel information.
- Delete hotel records.
- Manage hotel details through a graphical user interface.

## Technologies Used

- Java
- Java Swing
- Microsoft SQL Server
- JDBC (Java Database Connectivity)
- Visual Studio Code

## Database

Database name: `BizVoyageDB`

Table name: `Hotels`

The Hotels table contains:
- HotelID
- HotelName
- City
- Country
- PricePerNight
- StarRating
- HasMeetingRoom
- HasCoworking

## JDBC Driver

The Microsoft SQL Server JDBC driver is located in:

`lib/mssql-jdbc-13.6.0.jre11.jar`

## Database Setup

1. Open SQL Server Management Studio.
2. Connect to the SQL Server instance.
3. Open `BizVoyageDB.sql`.
4. Execute the SQL script.
5. The database and Hotels table will be created if they do not already exist.

## Running the Application

1. Open the project in Visual Studio Code.
2. Make sure the SQL Server service is running.
3. Make sure the JDBC driver is available in the `lib` folder.
4. Open `src/bizvoyage/HotelList.java`.
5. Run the Java application.

## Main Application

Main class: `bizvoyage.HotelList`

## Project Structure

- `.vscode` - Java project settings
- `bin` - Compiled Java files
- `lib` - JDBC driver
- `src/bizvoyage` - Java source files
- `BizVoyageDB.sql` - Database setup script

## Project Purpose

The purpose of this project is to demonstrate Java GUI programming and database connectivity using SQL Server and JDBC.


## Student Information

- Student Name: ESEN LAZARYAN
- Faculty / Student Number: 2444450

## Database Connection

- SQL Server Instance: localhost\SQLEXPRESS
- Database: BizVoyageDB
- Authentication: Windows Authentication
- Connection: JDBC
