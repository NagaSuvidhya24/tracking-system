# 🚀 Ticketing System Setup Guide

This guide will help you set up and run the Ticketing System project on your local machine.

## 📋 Prerequisites

Before you begin, make sure you have the following installed:

- **Java 17+** - [Download from Oracle](https://www.oracle.com/java/technologies/downloads/) or use OpenJDK
- **Maven 3.6+** - [Download from Apache Maven](https://maven.apache.org/download.cgi)
- **Node.js 18+** - [Download from Node.js](https://nodejs.org/)
- **PostgreSQL 14+** - [Download from PostgreSQL](https://www.postgresql.org/download/)

## 🗄️ Database Setup

1. **Install PostgreSQL** and start the service
2. **Create a new database:**
   ```sql
   CREATE DATABASE ticketing_system;
   ```
3. **Update database credentials** in `backend/src/main/resources/application.properties`:
   ```properties
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

## 🔧 Backend Setup

1. **Navigate to the backend directory:**
   ```bash
   cd backend
   ```

2. **Install dependencies:**
   ```bash
   mvn clean install
   ```

3. **Run the Spring Boot application:**
   ```bash
   mvn spring-boot:run
   ```

4. **Verify the backend is running:**
   - Open [http://localhost:8080/api-docs](http://localhost:8080/api-docs) for API documentation
   - The application will create all necessary database tables automatically

## 🎨 Frontend Setup

1. **Navigate to the frontend directory:**
   ```bash
   cd frontend
   ```

2. **Install dependencies:**
   ```bash
   npm install
   ```

3. **Run the Next.js development server:**
   ```bash
   npm run dev
   ```

4. **Verify the frontend is running:**
   - Open [http://localhost:3000](http://localhost:3000) in your browser

## 🔑 Default Users

The system comes with pre-configured users for testing:

| Role | Username | Email | Password |
|------|----------|-------|----------|
| **Admin** | admin | admin@system.com | admin123 |
| **Support Agent** | agent | agent@system.com | agent123 |
| **User** | user | user@system.com | user123 |

## 🏗️ Project Structure

```
tracking system/
├── backend/                 # Spring Boot application
│   ├── src/main/java/
│   │   ├── com/ticketing/
│   │   │   ├── config/     # Configuration classes
│   │   │   ├── controller/ # REST API controllers
│   │   │   ├── dto/        # Data Transfer Objects
│   │   │   ├── entity/     # JPA entities
│   │   │   ├── repository/ # Data access layer
│   │   │   ├── security/   # Security configuration
│   │   │   └── service/    # Business logic
│   │   └── resources/
│   │       └── application.properties
│   └── pom.xml
├── frontend/               # Next.js application
│   ├── src/
│   │   ├── app/           # Next.js app directory
│   │   ├── components/    # React components
│   │   └── stores/        # State management
│   ├── package.json
│   └── tailwind.config.js
└── README.md
```

## 🚀 Running the Application

1. **Start the backend:**
   ```bash
   cd backend
   mvn spring-boot:run
   ```

2. **Start the frontend (in a new terminal):**
   ```bash
   cd frontend
   npm run dev
   ```

3. **Access the application:**
   - Frontend: [http://localhost:3000](http://localhost:3000)
   - Backend API: [http://localhost:8080/api](http://localhost:8080/api)
   - API Documentation: [http://localhost:8080/api-docs](http://localhost:8080/api-docs)

## 🧪 Testing the System

1. **Login with default credentials** (see table above)
2. **Create a new ticket** as a regular user
3. **Switch to admin account** to manage users and tickets
4. **Test different roles** and permissions

## 🔧 Configuration Options

### Backend Configuration

Edit `backend/src/main/resources/application.properties`:

- **Database**: Change PostgreSQL connection details
- **JWT**: Update JWT secret and expiration time
- **Email**: Configure SMTP settings for notifications
- **File Upload**: Adjust maximum file size limits

### Frontend Configuration

Edit `frontend/next.config.js`:

- **API Proxy**: Update backend API URL if needed
- **CORS**: Configure allowed origins

## 🐛 Troubleshooting

### Common Issues

1. **Database Connection Error:**
   - Verify PostgreSQL is running
   - Check database credentials in `application.properties`
   - Ensure database `ticketing_system` exists

2. **Port Already in Use:**
   - Backend: Change `server.port` in `application.properties`
   - Frontend: Change port in `package.json` scripts

3. **Dependencies Issues:**
   - Backend: Run `mvn clean install`
   - Frontend: Delete `node_modules` and run `npm install`

4. **CORS Issues:**
   - Check CORS configuration in `SecurityConfig.java`
   - Verify frontend URL in `cors.allowed-origins`

### Logs

- **Backend logs** appear in the terminal running `mvn spring-boot:run`
- **Frontend logs** appear in the terminal running `npm run dev`
- **Browser console** shows frontend errors and API calls

## 📚 API Endpoints

### Authentication
- `POST /api/auth/login` - User login
- `POST /api/auth/register` - User registration
- `GET /api/auth/profile` - Get current user profile

### Tickets
- `GET /api/tickets` - Get all tickets (Admin/Agent)
- `GET /api/tickets/my-tickets` - Get user's tickets
- `POST /api/tickets` - Create new ticket
- `PUT /api/tickets/{id}` - Update ticket
- `DELETE /api/tickets/{id}` - Delete ticket (Admin)

### Users
- `GET /api/users` - Get all users (Admin)
- `POST /api/users` - Create user (Admin)
- `PUT /api/users/{id}` - Update user (Admin)
- `DELETE /api/users/{id}` - Delete user (Admin)

## 🚀 Deployment

### Backend Deployment
1. Build JAR: `mvn clean package`
2. Run: `java -jar target/ticketing-system-1.0.0.jar`

### Frontend Deployment
1. Build: `npm run build`
2. Start: `npm start`

## 📞 Support

If you encounter any issues:

1. Check the troubleshooting section above
2. Review the logs for error messages
3. Verify all prerequisites are installed
4. Ensure database is accessible and configured correctly

## 🎉 Success!

Once everything is running, you should see:
- ✅ Backend running on port 8080
- ✅ Frontend running on port 3000
- ✅ Database tables created automatically
- ✅ Default users available for testing
- ✅ API documentation accessible

Happy ticketing! 🎫 