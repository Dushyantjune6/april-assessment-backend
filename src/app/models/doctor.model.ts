export interface Doctor {
  id?: number;
  name: string;
  specialization: string;
}

export interface DoctorRequest {
  name: string;
  specialization: string;
}

export interface DoctorResponse {
  id: number;
  name: string;
  specialization: string;
}

// Made with Bob
