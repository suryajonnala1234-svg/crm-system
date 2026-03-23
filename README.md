# 💼 Spring Boot Enterprise CRM System

A full-stack Customer Relationship Management (CRM) web application built using **Java Spring Boot**, **Spring Security (JWT)**, and **MySQL**. It features a modern, responsive Glassmorphism frontend using **Bootstrap 5** and **Chart.js** for real-time analytics.

![App Screenshot](https://via.placeholder.com/800x400.png?text=Enterprise+CRM+Dashboard) <!-- Add your own screenshot later! -->

## ✨ Key Features

🔐 **Role-Based Access Control (RBAC) & Security**
- Secure JWT-based Authentication
- Dual user roles: **Admin** and **Employee**
- Protected backend API endpoints (`@PreAuthorize`)
- Admin-only privileges (e.g., Deleting users, Deleting customers)

👥 **Customer Management**
- Complete CRUD functionality for customers
- Track customer status lifecycle (`LEAD`, `PROSPECT`, `ACTIVE`, `INACTIVE`)
- Add specific notes to customer profiles
- Real-time frontend search and filtering by status
- Export customer lists to `.csv` format instantly

📈 **Analytics & Interactions Tracking**
- Beautiful Chart.js Dashboard visualising data
- Track the sales pipeline (how many Leads vs Active clients)
- Log and track interactions (Calls, Emails, Meetings) per customer
- Detailed Reports page with bar charts displaying recent interaction types

## 🛠️ Technology Stack

**Backend:**
- Java 21
- Spring Boot 3.2.x 
- Spring Security (JWT Tokens)
- Spring Data JPA (Hibernate)
- MySQL Database
- Maven

**Frontend:**
- HTML5 / Vanilla CSS3 / JavaScript
- Bootstrap 5.3 + Bootstrap Icons
- Chart.js (Data Visualization)
- Fetch API (for seamless asynchronous REST API calls)

## 🚀 Getting Started

### 1. Prerequisites
- **Java 17 or higher** installed
- **MySQL Server** installed and running
- **Maven** (Optional, project includes `mvnw` wrapper)

### 2. Database Configuration
Create a secure database user and database for the application.

```sql
CREATE DATABASE crm_db;
```

Copy the application properties template to initialize your configuration securely:
```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

Open `src/main/resources/application.properties` and replace:
1. `spring.datasource.password=` with your MySQL password.
2. `jwt.secret=` with a secure, random Base64 string.

*(Note: The `application.properties` file is blocked by `.gitignore` to prevent secret leaking on GitHub).*

### 3. Running the Application
Open a terminal in the project directory and run:

**(Windows - PowerShell)**
```powershell
.\mvnw.cmd spring-boot:run
```

**(Mac / Linux)**
```bash
./mvnw spring-boot:run
```

Once the application starts, it will automatically connect to MySQL and execute Hibernate DDL to construct the database schema. 

### 4. Accessing the Application
Open a browser and navigate to:
👉 **http://localhost:8080/register.html**

1. Create a user account and explicitly select the **Admin** role.
2. Log in using the new account.
3. Access the dashboard to view the CRM application.

## 🗄️ Project Architecture

This application employs a classic 3-Tier MVC architecture:
1. **Frontend / Presentation Layer:** Pre-rendered HTML screens interacting dynamically via JavaScript Fetch.
2. **Business Logic Layer:** Spring Boot REST Controllers, routing requests to Repositories. Spring Security intercepts invalid/expired tokens via `AuthTokenFilter`.
3. **Data Access Layer:** Spring Data JPA communicating securely to the MySQL datastore.

## 📝 License
This project is open-source and available under the MIT License.
