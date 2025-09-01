# 🎓 Ticketing System

A full-stack ticketing system for IT support and customer service management with role-based access control.

## 🏗️ Architecture

- **Backend**: Spring Boot (Java) with PostgreSQL
- **Frontend**: Next.js (React-based framework)
- **Database**: PostgreSQL
- **Authentication**: JWT-based with role-based access control

## ✨ Features

### Core Features
- 🔐 Authentication & Authorization (User, Support Agent, Admin roles)
- 🎫 Ticket lifecycle management (Open → In Progress → Resolved → Closed)
- 💬 Comment system with timestamps
- 👥 Role-based access control
- 📊 User dashboard for ticket management
- 🛠️ Admin panel for user and ticket management

### Advanced Features
- 📧 Email notifications
- 🔍 Search and filtering capabilities
- ⚡ Priority-based ticket management
- 📎 File attachments support
- ⭐ Ticket resolution rating system

## 🚀 Quick Start

### Prerequisites
- Java 17+
- Node.js 18+
- PostgreSQL 14+
- Maven

### Backend Setup
```bash
cd backend
mvn spring-boot:run
```

### Frontend Setup
```bash
cd frontend
npm install
npm run dev
```

### Database Setup
1. Create PostgreSQL database named `ticketing_system`
2. Update `backend/src/main/resources/application.properties` with your database credentials
3. Run the application - tables will be created automatically

## 📁 Project Structure

```
tracking system/
├── backend/                 # Spring Boot application
│   ├── src/main/java/
│   ├── src/main/resources/
│   └── pom.xml
├── frontend/               # Next.js application
│   ├── src/
│   ├── public/
│   └── package.json
└── README.md
```

## 🔑 Default Users

- **Admin**: admin@system.com / admin123
- **Support Agent**: agent@system.com / agent123
- **User**: user@system.com / user123

## 🛡️ Security

- JWT-based authentication
- Role-based access control
- Password encryption
- CORS configuration
- Input validation and sanitization

## 📝 API Documentation

The API documentation will be available at `http://localhost:8080/swagger-ui.html` when the backend is running. 