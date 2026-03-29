import { AppointmentResponse } from './appointment.model';

export interface Consultation {
  id?: number;
  appointmentId: number;
  bloodPressure?: string;
  temperature?: number;
  notes?: string;
}

export interface ConsultationRequest {
  appointmentId: number;
  bloodPressure?: string;
  temperature?: number;
  notes?: string;
}

export interface ConsultationResponse {
  id: number;
  appointment: AppointmentResponse;
  bloodPressure?: string;
  temperature?: number;
  notes?: string;
}

// Made with Bob
