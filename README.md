# Finance Data Processing and Access Control Backend

## Project Overview

This project is a backend system for a Finance Dashboard that manages financial records and user access based on roles.

It allows different users (Admin, Analyst, Viewer) to interact with financial data based on permissions and provides summary analytics for dashboard visualization.


## Tech Stack

* Java
* Spring Boot
* Spring Security (Role-Based Access Control)
* Hibernate / JPA
* MySQL
* Maven
* Postman (for API testing)

---

## User Roles and Permissions

### Admin

* Full access
* Create, update, delete users
* Manage financial records

### Analyst

* View financial records
* Access dashboard insights

### Viewer

* Read-only access to dashboard data

---

## Features

### User Management

* Create users
* Assign roles
* Activate or deactivate users

### Financial Records Management

* Add income or expense
* Update records
* Delete records
* Filter by category, type, and date

### Dashboard APIs

* Total income
* Total expense
* Net balance
* Category-wise summary
* Monthly trends

### Access Control

* Role-based authorization using Spring Security
* Restricted endpoints based on user roles

### Validation and Error Handling

* Input validation using annotations
* Global exception handling
* Proper HTTP status codes

---

## API Endpoints

### User APIs

* POST /users -> Create user
* GET /users -> Get all users
* PUT /users/{id} -> Update user
* DELETE /users/{id} -> Disable user

### Transaction APIs

* POST /transactions -> Create record
* GET /transactions -> Get all records
* PUT /transactions/{id} -> Update record
* DELETE /transactions/{id} -> Delete record

### Dashboard APIs

* GET /dashboard/summary
* GET /dashboard/category-wise
* GET /dashboard/monthly-trends

---

## Database Schema

### User Table

* id
* name
* email
* password
* role
* status

### Transaction Table

* id
* amount
* type (INCOME or EXPENSE)
* category
* date
* description
* createdBy

---

## How to Run the Project

1. Clone the repository
   git clone https://github.com/your-username/finance-backend.git

2. Open in IntelliJ or Eclipse

3. Configure MySQL in application.properties

4. Run the Spring Boot application

5. Test APIs using Postman

---

## Assumptions

* Authentication is basic or mock-based if JWT is not implemented
* Role-based access is enforced at API level
* Data is stored in MySQL database

---

## Optional Enhancements

* JWT authentication
* Pagination support
* Swagger API documentation
* Soft delete functionality

---

## Conclusion

This project demonstrates backend design principles including API structuring, role-based access control, data management, and dashboard analytics.

It focuses on clean architecture, maintainability, and real-world backend practices.
