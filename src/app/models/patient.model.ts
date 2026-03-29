export interface Patient {
  id?: number;
  name: string;
  gender: string;
  age: number;
  phone: string;
}

export interface PatientRequest {
  name: string;
  gender: string;
  age: number;
  phone: string;
}

export interface PatientResponse {
  id: number;
  name: string;
  gender: string;
  age: number;
  phone: string;
}

// Made with Bob
