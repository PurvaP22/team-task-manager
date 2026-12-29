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

##Application Screenshots
### Login Page
<img width="676" height="709" alt="login" src="https://github.com/user-attachments/assets/925263e0-87e3-4c61-8e71-1a17f160579a" />
### Admin Dashboard
<img width="1342" height="718" alt="admin dashboard" src="https://github.com/user-attachments/assets/5ea45447-b456-42ed-a1ce-f8962e8cd99b" />
###Task Management
<img width="1336" height="716" alt="task management" src="https://github.com/user-attachments/assets/23ab2341-7ad4-4316-b55a-89670a56a037" />
###Project Management
<img width="1344" height="713" alt="project management" src="https://github.com/user-attachments/assets/8cec383c-36c6-470c-ba19-b25b25645836" />
###Team Management
<img width="1361" height="714" alt="team management" src="https://github.com/user-attachments/assets/e4a10f70-834d-4df5-b5b7-c61d9c90990b" />
#### User Dashboard
<img width="1342" height="691" alt="image" src="https://github.com/user-attachments/assets/6c5b2de6-848e-4a35-9a78-5364db04a380" />

#### My Tasks
<img width="1359" height="689" alt="usertasksdb" src="https://github.com/user-attachments/assets/a3253e41-c9ff-45f8-b787-030abe687670" />

####My Team
<img width="1351" height="707" alt="user team" src="https://github.com/user-attachments/assets/921f8e1f-47a1-42f8-90ce-a70f0f9a17c6" />
###Notifications
<img width="1344" height="715" alt="image" src="https://github.com/user-attachments/assets/c27d3dd5-3e62-49fe-bf9c-f05e1b7eaa40" />


## Current Development Status

The application's core functionality has been implemented.

Some features are being refined, including:

- Notification handling
- Task status synchronization
- Team member page improvements
- UI consistency and responsiveness

## Future Improvements
- Enhanced task filtering and searching
- Dashboard analytics
- Additional automated testing
- Deployment

## Author

Developed as a personal portfolio project to demonstrate
Java backend development, REST API design, authentication,
database integration, and full-stack development skills.
