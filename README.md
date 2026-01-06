# University Results Management System
A Java Servlet and JDBC based MVC web application that allows students to register, log in, and view academic results with percentage calculation.

## Tech Stack
- Java (Servlets)
- JDBC
- MySQL
- HTML & CSS
- Apache Tomcat

## Features
- Student Registration
- Login Authentication
- View Results using Student ID
- Percentage Calculation
- Session Management

## Architecture
- MVC-based design
- Servlet Controllers handle requests
- DAO layer manages database operations
- HTML pages act as the view layer

## Database Schema
**Example Table Name:** `uniresults`

| Column   | Type         |
|----------|--------------|
| id       | INT (PK)     |
| name     | VARCHAR(100) |
| marks1   | INT          |
| marks2   | INT          |
| marks3   | INT          |
| email    | VARCHAR(100) |
| phone    | VARCHAR(15)  |
| password | VARCHAR(50)  |

## How to Run
1. Clone the repository
```bash
git clone https://github.com/adityaff10/university-results-management-system.git
```

2. Import into Eclipse as Dynamic Web Project

3. Configure MySQL:
```sql
CREATE DATABASE feb;
```
   - Create the `uniresults` table using the schema above.

4. Update DB credentials in `StudentDAO.java`

5. Deploy on Apache Tomcat and run

## Learning Outcome
- Hands-on experience with Java Servlets
- JDBC CRUD operations
- Session handling
- MVC design pattern