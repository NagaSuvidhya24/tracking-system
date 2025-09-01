Write-Host "🎓 Starting Ticketing System..." -ForegroundColor Green
Write-Host ""

Write-Host "🔧 Starting Backend (Spring Boot)..." -ForegroundColor Yellow
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd backend; mvn spring-boot:run" -WindowStyle Normal

Write-Host ""
Write-Host "⏳ Waiting for backend to start..." -ForegroundColor Cyan
Start-Sleep -Seconds 10

Write-Host "🎨 Starting Frontend (Next.js)..." -ForegroundColor Yellow
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd frontend; npm run dev" -WindowStyle Normal

Write-Host ""
Write-Host "🚀 Ticketing System is starting up!" -ForegroundColor Green
Write-Host ""
Write-Host "📍 Backend: http://localhost:8080" -ForegroundColor Blue
Write-Host "📍 Frontend: http://localhost:3000" -ForegroundColor Blue
Write-Host "📍 API Docs: http://localhost:8080/api-docs" -ForegroundColor Blue
Write-Host ""
Write-Host "🔑 Default Users:" -ForegroundColor Magenta
Write-Host "   Admin: admin@system.com / admin123" -ForegroundColor White
Write-Host "   Agent: agent@system.com / agent123" -ForegroundColor White
Write-Host "   User:  user@system.com / user123" -ForegroundColor White
Write-Host ""
Write-Host "Press any key to exit this script..." -ForegroundColor Gray
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown") 