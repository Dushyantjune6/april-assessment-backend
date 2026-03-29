# OPD Management System - Complete Setup Guide

This guide will help you set up and run the complete OPD Management System with both backend (Spring Boot) and frontend (Angular).

## System Requirements

### Backend Requirements
- Java 17 or higher
- Maven 3.6 or higher
- MySQL 8.0 or higher (or H2 for testing)

### Frontend Requirements
- Node.js 18 or higher
- npm 9 or higher
- Angular CLI 19 or higher

## Step 1: Database Setup

### Option A: Using MySQL (Recommended for Production)

1. Install MySQL if not already installed

2. Create a database:
```sql
CREATE DATABASE opd_db;
```

3. Create a user (optional):
```sql
CREATE USER 'opd_user'@'localhost' IDENTIFIED BY 'opd_password';
GRANT ALL PRIVILEGES ON opd_db.* TO 'opd_user'@'localhost';
FLUSH PRIVILEGES;
```

4. Update backend `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/opd_db
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update
```

### Option B: Using H2 (For Development/Testing)

Update backend `application.properties`:
```properties
spring.datasource.url=jdbc:h2:mem:opd_db
spring.datasource.driver-class-name=org.h2.Driver
spring.h2.console.enabled=true
spring.jpa.hibernate.ddl-auto=create-drop
```

## Step 2: Backend Setup

1. Navigate to the backend directory:
```bash
cd /Users/dushyantmalviya/Downloads/module
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

Or run the JAR file:
```bash
java -jar target/module-0.0.1-SNAPSHOT.jar
```

4. Verify the backend is running:
- Open browser: `http://localhost:8080`
- Check H2 console (if using H2): `http://localhost:8080/h2-console`

## Step 3: Add Sample Data (Optional but Recommended)

Before using the frontend, add some doctors to the database. You can use any REST client (Postman, curl, etc.):

### Add Doctors via curl:

```bash
# Doctor 1
curl -X POST http://localhost:8080/api/doctors \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Dr. John Smith",
    "specialization": "General Medicine"
  }'

# Doctor 2
curl -X POST http://localhost:8080/api/doctors \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Dr. Sarah Johnson",
    "specialization": "Cardiology"
  }'

# Doctor 3
curl -X POST http://localhost:8080/api/doctors \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Dr. Michael Brown",
    "specialization": "Pediatrics"
  }'
```

### Or use Postman:
- Method: POST
- URL: `http://localhost:8080/api/doctors`
- Headers: `Content-Type: application/json`
- Body (raw JSON):
```json
{
  "name": "Dr. John Smith",
  "specialization": "General Medicine"
}
```

## Step 4: Frontend Setup

1. Navigate to the frontend directory:
```bash
cd /Users/dushyantmalviya/Desktop/opd-frontend
```

2. Install dependencies:
```bash
npm install
```

3. Verify the API URL in environment file:
```bash
cat src/environments/environment.ts
```

Should show:
```typescript
export const environment = {
  production: false,
  apiUrl: 'http://localhost:8080/api'
};
```

4. Start the Angular development server:
```bash
npm start
```

Or:
```bash
ng serve
```

5. Open your browser and navigate to:
```
http://localhost:4200
```

## Step 5: Using the Application

### 1. Patient Management
- Click on "Patients" in the navigation menu
- Click "Add New Patient" to register a patient
- Fill in the form: Name, Gender, Age, Phone (10 digits)
- Click "Register"
- Use the search bar to find patients by name or phone

### 2. Appointment Booking
- Click on "Appointments" in the navigation menu
- Click "Book New Appointment"
- Select a patient from the dropdown
- Select a doctor from the dropdown
- Choose date and time (must be in the future)
- Click "Book"
- View today's appointments in the first table
- Mark appointments as completed when done

### 3. Consultation Management
- Click on "Consultations" in the navigation menu
- Click "Add New Consultation"
- Select a completed appointment from the dropdown
- Enter vitals: Blood Pressure (e.g., 120/80), Temperature (e.g., 98.6)
- Add doctor's notes
- Click "Save"
- View all consultations in card format

## Troubleshooting

### Backend Issues

**Problem: Port 8080 already in use**
```bash
# Find process using port 8080
lsof -i :8080
# Kill the process
kill -9 <PID>
```

**Problem: Database connection failed**
- Check MySQL is running: `sudo systemctl status mysql`
- Verify credentials in `application.properties`
- Check database exists: `SHOW DATABASES;`

**Problem: Build failed**
- Clean Maven cache: `mvn clean`
- Update dependencies: `mvn dependency:resolve`
- Check Java version: `java -version`

### Frontend Issues

**Problem: Port 4200 already in use**
```bash
# Kill process on port 4200
lsof -i :4200
kill -9 <PID>
```

Or run on different port:
```bash
ng serve --port 4300
```

**Problem: CORS errors**
Add CORS configuration to backend:

Create `WebConfig.java`:
```java
package com.opd.module.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("http://localhost:4200")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH")
                .allowedHeaders("*")
                .allowCredentials(true);
    }
}
```

**Problem: npm install fails**
```bash
# Clear npm cache
npm cache clean --force
# Delete node_modules and package-lock.json
rm -rf node_modules package-lock.json
# Reinstall
npm install
```

**Problem: Module not found errors**
- Ensure all imports are correct
- Check file paths are relative to the file
- Restart the dev server

## Testing the Complete Flow

1. **Register a Patient**
   - Go to Patients page
   - Add a new patient with all details

2. **Book an Appointment**
   - Go to Appointments page
   - Book an appointment for the patient with a doctor
   - Set a future date/time

3. **Complete the Appointment**
   - In Appointments page, click "Complete" button
   - The appointment status changes to "Completed"

4. **Add Consultation**
   - Go to Consultations page
   - Add consultation for the completed appointment
   - Enter vitals and notes

5. **View History**
   - View all consultations
   - Search and filter as needed

## Production Deployment

### Backend
1. Update `application.properties` for production database
2. Build: `mvn clean package -DskipTests`
3. Deploy JAR to server
4. Run with production profile: `java -jar -Dspring.profiles.active=prod module.jar`

### Frontend
1. Update `environment.ts` with production API URL
2. Build: `ng build --configuration production`
3. Deploy `dist/` folder to web server (Nginx, Apache, etc.)

## API Documentation

Once the backend is running, you can access:
- Swagger UI (if configured): `http://localhost:8080/swagger-ui.html`
- API endpoints: `http://localhost:8080/api/`

## Support

For issues or questions:
1. Check the logs in backend console
2. Check browser console for frontend errors
3. Verify all services are running
4. Check database connectivity

## Project Structure Summary

```
OPD Management System/
├── Backend (Spring Boot)
│   └── /Users/dushyantmalviya/Downloads/module/
│       ├── src/main/java/com/opd/module/
│       │   ├── controller/
│       │   ├── service/
│       │   ├── repository/
│       │   ├── entity/
│       │   └── dto/
│       └── src/main/resources/
│           └── application.properties
│
└── Frontend (Angular)
    └── /Users/dushyantmalviya/Desktop/opd-frontend/
        └── src/app/
            ├── components/
            ├── services/
            ├── models/
            └── environments/
```

## Next Steps

1. Add authentication and authorization
2. Implement role-based access control (RBAC)
3. Add more features like:
   - Patient medical history
   - Prescription management
   - Billing system
   - Reports and analytics
4. Add unit and integration tests
5. Implement proper error handling
6. Add loading indicators
7. Implement pagination for large datasets

Happy coding! 🚀