import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ConsultationRequest, ConsultationResponse } from '../models/consultation.model';
import { environment } from '../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class ConsultationService {
  private apiUrl = `${environment.apiUrl}/consultations`;

  constructor(private http: HttpClient) { }

  createConsultation(consultation: ConsultationRequest): Observable<ConsultationResponse> {
    return this.http.post<ConsultationResponse>(this.apiUrl, consultation);
  }

  getConsultationById(id: number): Observable<ConsultationResponse> {
    return this.http.get<ConsultationResponse>(`${this.apiUrl}/${id}`);
  }

  getAllConsultations(): Observable<ConsultationResponse[]> {
    return this.http.get<ConsultationResponse[]>(this.apiUrl);
  }

  updateConsultation(id: number, consultation: ConsultationRequest): Observable<ConsultationResponse> {
    return this.http.put<ConsultationResponse>(`${this.apiUrl}/${id}`, consultation);
  }

  deleteConsultation(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  getConsultationByAppointmentId(appointmentId: number): Observable<ConsultationResponse> {
    return this.http.get<ConsultationResponse>(`${this.apiUrl}/appointment/${appointmentId}`);
  }
}

// Made with Bob
