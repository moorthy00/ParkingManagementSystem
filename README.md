# Parking Management System

![CI](https://github.com/moorthy00/ParkingManagementSystem/actions/workflows/ci.yml/badge.svg)

A web-based parking management application for booking, managing, and tracking parking slots. Administrators can monitor slot availability and bookings, while users can log in and book a slot.

## Contents

- `LoginServlet.java`, `BookingServlet.java` - Java servlets handling login and bookings
- `DBConnection.java` - database connection helper
- `login.jsp`, `dashboard.jsp` - web UI pages
- `parking.sql` - database schema to create the required tables

## Run locally

1. Create the database from `parking.sql` (MySQL) and update the connection settings in `DBConnection.java`.
2. Deploy the servlets/JSPs on a Java servlet container such as Apache Tomcat.
3. Open the app in a browser and log in.

Exact deployment settings (context path, database credentials) are not stored in this repository; configure them in `DBConnection.java` before running.
