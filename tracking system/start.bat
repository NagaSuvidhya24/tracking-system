@echo off
echo 🎓 Starting Ticketing System...
echo.

echo 🔧 Starting Backend (Spring Boot)...
start "Backend" cmd /k "cd backend && mvn spring-boot:run"

echo.
echo ⏳ Waiting for backend to start...
timeout /t 10 /nobreak >nul

echo 🎨 Starting Frontend (Next.js)...
start "Frontend" cmd /k "cd frontend && npm run dev"

echo.
echo 🚀 Ticketing System is starting up!
echo.
echo 📍 Backend: http://localhost:8080
echo 📍 Frontend: http://localhost:3000
echo 📍 API Docs: http://localhost:8080/api-docs
echo.
echo 🔑 Default Users:
echo    Admin: admin@system.com / admin123
echo    Agent: agent@system.com / agent123
echo    User:  user@system.com / user123
echo.
echo Press any key to exit this script...
pause >nul 