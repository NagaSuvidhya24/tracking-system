-- 🎓 Ticketing System Database Setup
-- Run this script in PostgreSQL to create the database

-- Create the database (run this as superuser)
CREATE DATABASE ticketing_system;

-- Connect to the database
\c ticketing_system;

-- Note: Tables will be created automatically by Hibernate/JPA
-- when you run the Spring Boot application with:
-- spring.jpa.hibernate.ddl-auto=update

-- Optional: Create a dedicated user for the application
-- CREATE USER ticketing_user WITH PASSWORD 'your_secure_password';
-- GRANT ALL PRIVILEGES ON DATABASE ticketing_system TO ticketing_user;
-- GRANT ALL PRIVILEGES ON SCHEMA public TO ticketing_user;

-- Verify the database was created
SELECT current_database();

-- Show all databases
\l 