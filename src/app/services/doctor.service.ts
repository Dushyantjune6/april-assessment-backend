import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { DoctorRequest, DoctorResponse } from '../models/doctor.model';
import { environment } from '../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class DoctorService {
  private apiUrl = `${environment.apiUrl}/doctors`;

  constructor(private http: HttpClient) { }

  createDoctor(doctor: DoctorRequest): Observable<DoctorResponse> {
    return this.http.post<DoctorResponse>(this.apiUrl, doctor);
  }

  getDoctorById(id: number): Observable<DoctorResponse> {
    return this.http.get<DoctorResponse>(`${this.apiUrl}/${id}`);
  }

  getAllDoctors(): Observable<DoctorResponse[]> {
    return this.http.get<DoctorResponse[]>(this.apiUrl);
  }

  updateDoctor(id: number, doctor: DoctorRequest): Observable<DoctorResponse> {
    return this.http.put<DoctorResponse>(`${this.apiUrl}/${id}`, doctor);
  }

  deleteDoctor(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  searchDoctorsBySpecialization(specialization: string): Observable<DoctorResponse[]> {
    return this.http.get<DoctorResponse[]>(`${this.apiUrl}/search?specialization=${specialization}`);
  }
}

// Made with Bob
