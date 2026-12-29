# Team Task Manager

A full-stack web application developed using Java, Spring Boot, MySQL, HTML, CSS, and JavaScript to manage team tasks, track progress, and improve collaboration.

The application provides role-based access for administrators and team members, allowing them to manage assigned tasks through separate dashboards.

## Tech Stack

### Backend
- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- REST APIs
- JWT Authentication

### Frontend
- HTML5
- CSS3
- JavaScript
- Bootstrap

### Database
- MySQL

### Development Tools
- Visual Studio Code
- Maven
- Git & GitHub

## Features

### Authentication
- User registration and login
- JWT-based authentication
- Role-based access control
- Password encryption using BCrypt

### Admin Features
- Admin dashboard
- Create and assign tasks
- View and manage tasks
- Monitor task progress
- Manage team members

### Team Member Features
- User dashboard
- View assigned tasks
- Update task status
- Mark tasks as completed

### Additional Functionality
- RESTful API integration
- MySQL database persistence
- Task status tracking
- Notification functionality (under improvement)

## Project Structure

The application consists of:

- Backend: Spring Boot REST APIs, business logic,
  authentication, and database integration.
- Frontend: HTML, CSS, JavaScript, and Bootstrap
  pages for administrators and team members.
- Database: MySQL for storing application data.

## Installation and Setup

### Prerequisites

Install the following:

- Java JDK (compatible with the project's pom.xml)
- Maven
- MySQL
- Visual Studio Code or another Java IDE

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/team-task-manager.git
```

### 2. Configure MySQL

Create a database:

```sql
CREATE DATABASE task_manager;
```

### 3. Configure Environment Variables

Set the following environment variables:

```env
DB_PASSWORD=your_mysql_password
JWT_SECRET=your_secure_jwt_secret
```

Update the database username and connection URL if
your local MySQL configuration is different.

Never commit actual passwords or JWT secrets.

### 4. Run the Backend

Navigate to the backend directory containing pom.xml.

```bash
mvn spring-boot:run
```

The backend uses:

```text
http://localhost:8080
```

### 5. Run the Frontend

Open the frontend using a local development server,
such as VS Code Live Server.

Ensure the frontend API URLs point to the running backend.

## Screenshots

Screenshots of the application will be added soon.

Planned screenshots:

- Login Page
- Admin Dashboard
- User Dashboard
- Task Management
- Team Members

## Current Development Status

The application's core functionality has been implemented.

Some features are being refined, including:

- Notification handling
- Task status synchronization
- Team member page improvements
- UI consistency and responsiveness

## Future Improvements

- Improved notification system
- Enhanced task filtering and searching
- Dashboard analytics
- Additional automated testing
- Deployment

## Author

Developed as a personal portfolio project to demonstrate
Java backend development, REST API design, authentication,
database integration, and full-stack development skills.