# OPD Management System - Angular Frontend

A comprehensive Angular application for managing OPD (Outpatient Department) operations including patient registration, appointment booking, and consultation management.

## Features

### 1. Patient Management
- Register new patients with name, gender, age, and phone number
- View all registered patients
- Search patients by name or phone
- Edit and delete patient records

### 2. Appointment Booking
- Book appointments for patients with doctors
- View today's appointments
- View all appointments
- Mark appointments as completed
- Edit and delete appointments

### 3. Consultation Management
- Add consultation records for completed appointments
- Record vitals (blood pressure, temperature)
- Add doctor's notes
- View consultation history
- Filter consultations by patient

## Prerequisites

- Node.js (v18 or higher)
- npm (v9 or higher)
- Angular CLI (v19 or higher)

## Installation

1. Navigate to the project directory:
```bash
cd opd-frontend
```

2. Install dependencies:
```bash
npm install
```

## Configuration

The application is configured to connect to the backend API at `http://localhost:8080/api`.

To change the API URL, edit the file:
```
src/environments/environment.ts
```

```typescript
export const environment = {
  production: false,
  apiUrl: 'http://localhost:8080/api'  // Change this URL if needed
};
```

## Running the Application

1. Make sure the Spring Boot backend is running on `http://localhost:8080`

2. Start the Angular development server:
```bash
npm start
```
or
```bash
ng serve
```

3. Open your browser and navigate to:
```
http://localhost:4200
```

The application will automatically reload if you change any of the source files.

## Project Structure

```
opd-frontend/
├── src/
│   ├── app/
│   │   ├── components/          # UI Components
│   │   │   ├── patient/         # Patient management component
│   │   │   ├── appointment/     # Appointment booking component
│   │   │   └── consultation/    # Consultation management component
│   │   ├── models/              # TypeScript interfaces
│   │   │   ├── patient.model.ts
│   │   │   ├── doctor.model.ts
│   │   │   ├── appointment.model.ts
│   │   │   └── consultation.model.ts
│   │   ├── services/            # API services
│   │   │   ├── patient.service.ts
│   │   │   ├── doctor.service.ts
│   │   │   ├── appointment.service.ts
│   │   │   └── consultation.service.ts
│   │   ├── app.routes.ts        # Application routes
│   │   ├── app.config.ts        # Application configuration
│   │   ├── app.ts               # Root component
│   │   ├── app.html             # Root template
│   │   └── app.css              # Root styles
│   ├── environments/            # Environment configurations
│   │   └── environment.ts
│   ├── index.html               # Main HTML file
│   ├── main.ts                  # Application entry point
│   └── styles.css               # Global styles
├── angular.json                 # Angular CLI configuration
├── package.json                 # npm dependencies
└── tsconfig.json               # TypeScript configuration
```

## API Endpoints Used

### Patients
- `GET /api/patients` - Get all patients
- `POST /api/patients` - Create new patient
- `GET /api/patients/{id}` - Get patient by ID
- `PUT /api/patients/{id}` - Update patient
- `DELETE /api/patients/{id}` - Delete patient
- `GET /api/patients/search?name={name}` - Search patients by name

### Doctors
- `GET /api/doctors` - Get all doctors
- `POST /api/doctors` - Create new doctor
- `GET /api/doctors/{id}` - Get doctor by ID
- `PUT /api/doctors/{id}` - Update doctor
- `DELETE /api/doctors/{id}` - Delete doctor

### Appointments
- `GET /api/appointments` - Get all appointments
- `POST /api/appointments` - Create new appointment
- `GET /api/appointments/{id}` - Get appointment by ID
- `PUT /api/appointments/{id}` - Update appointment
- `DELETE /api/appointments/{id}` - Delete appointment
- `PATCH /api/appointments/{id}/complete` - Mark appointment as completed
- `GET /api/appointments/patient/{patientId}` - Get appointments by patient
- `GET /api/appointments/doctor/{doctorId}` - Get appointments by doctor

### Consultations
- `GET /api/consultations` - Get all consultations
- `POST /api/consultations` - Create new consultation
- `GET /api/consultations/{id}` - Get consultation by ID
- `PUT /api/consultations/{id}` - Update consultation
- `DELETE /api/consultations/{id}` - Delete consultation
- `GET /api/consultations/appointment/{appointmentId}` - Get consultation by appointment

## Building for Production

To build the project for production:

```bash
npm run build
```

The build artifacts will be stored in the `dist/` directory.

## Additional Commands

- `ng test` - Run unit tests
- `ng e2e` - Run end-to-end tests
- `ng lint` - Lint the code

## Technologies Used

- **Angular 19** - Frontend framework
- **TypeScript** - Programming language
- **RxJS** - Reactive programming
- **Angular Router** - Navigation
- **HttpClient** - HTTP communication
- **FormsModule** - Template-driven forms

## Notes

1. Make sure to add some doctors in the database before booking appointments
2. Appointments must be marked as completed before adding consultations
3. All date/time fields use the browser's local timezone
4. Phone numbers must be exactly 10 digits
5. The application uses standalone components (Angular 19 feature)

## Troubleshooting

### CORS Issues
If you encounter CORS errors, make sure the Spring Boot backend has CORS enabled:

```java
@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("http://localhost:4200")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH");
    }
}
```

### Connection Refused
If the application cannot connect to the backend:
1. Verify the backend is running on port 8080
2. Check the API URL in `src/environments/environment.ts`
3. Ensure there are no firewall issues

## License

This project is created for demonstration purposes.
