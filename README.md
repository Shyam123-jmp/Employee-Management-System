# Employee Management System

## Project Overview
The Employee Management System is a web-based application developed to manage employee information efficiently. It performs basic CRUD (Create, Read, Update, Delete) operations using Java Servlets and JDBC with a MySQL database.

## Technologies Used
- Java
- Jakarta Servlets
- JDBC
- MySQL
- HTML
- CSS
- Apache Tomcat 11
- Eclipse IDE

## Features
- **Insert Employee:** Add new employee details.
- **View Employees:** Retrieve and display employee records.
- **Update Employee:** Modify existing employee information.
- **Delete Employee:** Remove employee records from the database.
- **Database Connectivity:** Connect to MySQL using JDBC.
- **User Interface:** Simple web pages with HTML and CSS.

## Database Details

**Database Name:** `jdbc`

**Table Name:** `employee`

| Column Name | Data Type |
|---|---|
| emp_id | INT |
| emp_name | CHAR(20) |
| salary | DOUBLE |
| designation | VARCHAR(100) |

## How to Run the Project
1. Clone or download this repository.
2. Import the project into Eclipse IDE.
3. Configure Apache Tomcat 11.
4. Create a MySQL database named `jdbc`.
5. Create the `employee` table with the columns listed above.
6. Configure your MySQL username and password in the Java database connection code.
7. Run the project on the Tomcat server.
8. Open the application in your browser.

## Project Purpose
This project demonstrates practical implementation of Java Servlets, JDBC, MySQL database connectivity, and CRUD operations in a web application.
