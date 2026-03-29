import { PatientResponse } from './patient.model';
import { DoctorResponse } from './doctor.model';

export interface Appointment {
  id?: number;
  patientId: number;
  doctorId: number;
  appointmentTime: string;
  completed?: boolean;
}

export interface AppointmentRequest {
  patientId: number;
  doctorId: number;
  appointmentTime: string;
}

export interface AppointmentResponse {
  id: number;
  patient: PatientResponse;
  doctor: DoctorResponse;
  appointmentTime: string;
  completed: boolean;
}

// Made with Bob
