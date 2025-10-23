# Inventory Management (Spring Boot + SQL Server)

Minimal inventory backend with Thymeleaf UI.

## Prerequisites
- Java 21 (Temurin recommended)
- Maven 3.9+
- Microsoft SQL Server reachable at `localhost:1433` (or adjust URL)

## Environment
Set env vars (Windows CMD example):
```bat
set SPRING_DATASOURCE_URL=jdbc:sqlserver://localhost:1433;databaseName=InventoryPro;encrypt=true;trustServerCertificate=true
set SPRING_DATASOURCE_USERNAME=sa
set SPRING_DATASOURCE_PASSWORD=YourStrong!Passw0rd
set SERVER_PORT=8080
```
PowerShell:
```powershell
$env:SPRING_DATASOURCE_URL="jdbc:sqlserver://localhost:1433;databaseName=InventoryPro;encrypt=true;trustServerCertificate=true"
$env:SPRING_DATASOURCE_USERNAME="sa"
$env:SPRING_DATASOURCE_PASSWORD="YourStrong!Passw0rd"
$env:SERVER_PORT="8080"
```
Linux/macOS:
```bash
export SPRING_DATASOURCE_URL="jdbc:sqlserver://localhost:1433;databaseName=InventoryPro;encrypt=true;trustServerCertificate=true"
export SPRING_DATASOURCE_USERNAME=sa
export SPRING_DATASOURCE_PASSWORD=YourStrong!Passw0rd
export SERVER_PORT=8080
```

## Build & Run
```bash
./mvnw -U clean package
./mvnw spring-boot:run
```
Visit `http://localhost:8080/`.

- `/` → Home
- `/dashboard` → Dashboard
- `/products` → Product list (falls back to sample data if DB down)
- `/health/db` → DB connectivity JSON

## Configuration
Configured via `src/main/resources/application.properties` with env overrides. JPA uses `ddl-auto=none`.

## Troubleshooting
- Port 8080 in use:
  - Windows: `taskkill /F /IM java.exe`
  - Linux/WSL: `lsof -i :8080` then `kill <PID>`
- DB down: `/products` will show a fallback list and `/health/db` will report `DOWN`.

## CI
GitHub Actions workflow at `.github/workflows/build.yml` builds with Java 21, caches Maven, runs tests, and uploads the JAR.

## Docker
Build and run the container:
```bash
docker build -t inventory-app .
docker run --rm -p 8080:8080 \
  -e SPRING_DATASOURCE_URL="jdbc:sqlserver://host.docker.internal:1433;databaseName=InventoryPro;encrypt=true;trustServerCertificate=true" \
  -e SPRING_DATASOURCE_USERNAME=sa \
  -e SPRING_DATASOURCE_PASSWORD=YourStrong!Passw0rd \
  --name inventory inventory-app
```
