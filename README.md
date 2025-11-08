# 🎓 Student Result Portal

A simple Java and MySQL-based application to manage and view student exam results.

## 🛠️ Tech Stack
- Java (JDBC)
- MySQL Database
- MySQL Connector (JAR)
- IDE: Eclipse / IntelliJ

## ⚙️ Setup Instructions
1. **Create Database**
   ```sql
   CREATE DATABASE resultdb;
   USE resultdb;
   CREATE TABLE results (
       id INT AUTO_INCREMENT PRIMARY KEY,
       roll_no VARCHAR(20),
       name VARCHAR(50),
       subject VARCHAR(50),
       marks INT
   );
String url = "jdbc:mysql://localhost:3306/resultdb";
String user = "root";
String password = "root";


✨ Features

View, insert, update, and delete student results

Uses JDBC for database connectivity

Simple console-based interface

📌 Future Enhancements

Web version using Spring Boot + Thymeleaf

User login (Admin/Student)

CSV import/export for results
