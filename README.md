# 🚻 SanitationWatch - Public Toilet Locator & Feedback System

SanitationWatch is a web-based **Public Toilet Locator and Feedback Management System** developed using **Advanced Java**. The application enables users to locate nearby public toilets, submit feedback, and allows municipalities to manage sanitation facilities efficiently through a role-based portal.

---

## 📖 Project Overview

The objective of SanitationWatch is to improve public sanitation services by providing a centralized platform for users, municipalities, and administrators.

The system allows:
- Users to locate nearby public toilets and provide feedback.
- Municipalities to manage toilet information and monitor user feedback.
- Administrators to manage municipalities, users, and system activities.

---

## 👥 User Roles

### 👨‍💼 Admin

- Secure Login
- View Registered Users
- Add Municipality
- View Municipality Details
- Delete Municipality
- View User Feedback

---

### 👤 User

- User Registration
- Secure Login
- Locate Nearby Public Toilets
- Submit Feedback and Ratings
- View Own Feedback History
- Change Password

---

### 🏛 Municipality

- Secure Login
- Add Public Toilets
- View Toilet Details
- Delete Toilet Information
- View User Feedback
- Change Password

---

## 🛠 Technology Stack

### Backend
- Java (Advanced Java)
- Servlets
- JDBC

### Frontend
- JSP
- HTML5
- CSS3
- JavaScript
- Bootstrap

### Database
- MySQL

### Server
- Apache Tomcat

### IDE
- Eclipse IDE

### Version Control
- Git
- GitHub

---

## 🗄 Database Design

### Database Name

```
sanitationDB
```

### Tables

### Toilet

| Column | Description |
|---------|-------------|
| id | Primary Key |
| location | Toilet Location |
| type | Toilet Type |
| status | Availability Status |
| municipalityId | Municipality Reference |

---

### Feedback

| Column | Description |
|---------|-------------|
| id | Primary Key |
| userId | User Reference |
| toiletId | Toilet Reference |
| rating | User Rating |
| comments | Feedback |
| date | Submission Date |

---

### User

| Column | Description |
|---------|-------------|
| id | Primary Key |
| name | User Name |
| contact | Contact Number |
| email | Email Address |
| password | Password |

---

### Municipality

| Column | Description |
|---------|-------------|
| id | Primary Key |
| name | Municipality Name |
| zone | Area/Zone |
| contact | Contact Number |
| email | Email Address |
| password | Password |

---

## 📂 Project Structure

```
SanitationWatch
│
├── src/
├── WebContent/
│   ├── HTML
│   ├── JSP
│   ├── CSS
│   ├── JavaScript
│
├── Database/
├── README.md
```

---

## ⚙ Installation

### Clone Repository

```bash
git clone https://github.com/KarunaGirase/SanitationWatch.git
```

### Import Project

1. Open Eclipse IDE.
2. Import as **Dynamic Web Project**.
3. Configure Apache Tomcat Server.

### Database Setup

1. Install MySQL.
2. Create a database named:

```
sanitationDB
```

3. Create the required tables.
4. Update the JDBC connection details.

### Run the Application

Deploy the project on Apache Tomcat and open:

```
http://localhost:8080/SanitationWatch
```

---

## 📸 Screenshots

> Add screenshots of the following pages:

- Home Page
- Login Page
- User Dashboard
- Municipality Dashboard
- Admin Dashboard
- Public Toilet List
- Feedback Form

---

## 🎯 Key Features

- Role-Based Authentication
- Public Toilet Locator
- Feedback & Rating System
- Municipality Management
- User Management
- CRUD Operations
- Session Management
- Password Management
- MySQL Database Integration

---

## 📚 Concepts Used

- Advanced Java
- Servlets
- JSP
- JDBC
- MVC Architecture
- CRUD Operations
- Session Management
- MySQL
- Apache Tomcat

---

## 🚀 Future Enhancements

- Google Maps Integration for live toilet locations
- GPS-based nearest toilet search
- QR Code for toilet feedback
- Email notifications
- Complaint Management
- Mobile Application
- REST API Integration

---

## 👩‍💻 Author

**Karuna Girase**

- GitHub: https://github.com/KarunaGirase
- LinkedIn: https://www.linkedin.com/in/karuna-girase-8b467b2b4

---

## ⭐ Support

If you found this project useful, please consider giving it a ⭐ on GitHub.
