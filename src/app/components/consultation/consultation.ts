import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ConsultationService } from '../../services/consultation.service';
import { AppointmentService } from '../../services/appointment.service';
import { ConsultationRequest, ConsultationResponse } from '../../models/consultation.model';
import { AppointmentResponse } from '../../models/appointment.model';

@Component({
  selector: 'app-consultation',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './consultation.html',
  styleUrl: './consultation.css'
})
export class ConsultationComponent implements OnInit {
  consultations: ConsultationResponse[] = [];
  appointments: AppointmentResponse[] = [];
  showForm: boolean = false;
  isEditMode: boolean = false;
  editingConsultationId: number | null = null;
  selectedPatientId: number | null = null;

  consultation: ConsultationRequest = {
    appointmentId: 0,
    bloodPressure: '',
    temperature: 0,
    notes: ''
  };

  constructor(
    private consultationService: ConsultationService,
    private appointmentService: AppointmentService
  ) { }

  ngOnInit(): void {
    this.loadConsultations();
    this.loadCompletedAppointments();
  }

  loadConsultations(): void {
    this.consultationService.getAllConsultations().subscribe({
      next: (data) => {
        this.consultations = data;
      },
      error: (error) => {
        console.error('Error loading consultations:', error);
        alert('Failed to load consultations');
      }
    });
  }

  loadCompletedAppointments(): void {
    this.appointmentService.getAllAppointments().subscribe({
      next: (data) => {
        // Filter only completed appointments
        this.appointments = data.filter(apt => apt.completed);
      },
      error: (error) => {
        console.error('Error loading appointments:', error);
      }
    });
  }

  toggleForm(): void {
    this.showForm = !this.showForm;
    if (!this.showForm) {
      this.resetForm();
    }
  }

  resetForm(): void {
    this.consultation = {
      appointmentId: 0,
      bloodPressure: '',
      temperature: 0,
      notes: ''
    };
    this.isEditMode = false;
    this.editingConsultationId = null;
  }

  saveConsultation(): void {
    if (this.isEditMode && this.editingConsultationId) {
      this.consultationService.updateConsultation(this.editingConsultationId, this.consultation).subscribe({
        next: () => {
          alert('Consultation updated successfully');
          this.resetForm();
          this.showForm = false;
          this.loadConsultations();
        },
        error: (error) => {
          console.error('Error updating consultation:', error);
          alert('Failed to update consultation');
        }
      });
    } else {
      this.consultationService.createConsultation(this.consultation).subscribe({
        next: () => {
          alert('Consultation saved successfully');
          this.resetForm();
          this.showForm = false;
          this.loadConsultations();
        },
        error: (error) => {
          console.error('Error creating consultation:', error);
          alert('Failed to save consultation');
        }
      });
    }
  }

  editConsultation(consultation: ConsultationResponse): void {
    this.isEditMode = true;
    this.editingConsultationId = consultation.id;
    this.consultation = {
      appointmentId: consultation.appointment.id,
      bloodPressure: consultation.bloodPressure || '',
      temperature: consultation.temperature || 0,
      notes: consultation.notes || ''
    };
    this.showForm = true;
  }

  deleteConsultation(id: number): void {
    if (confirm('Are you sure you want to delete this consultation?')) {
      this.consultationService.deleteConsultation(id).subscribe({
        next: () => {
          alert('Consultation deleted successfully');
          this.loadConsultations();
        },
        error: (error) => {
          console.error('Error deleting consultation:', error);
          alert('Failed to delete consultation');
        }
      });
    }
  }

  viewPatientConsultations(patientId: number): void {
    this.selectedPatientId = patientId;
  }

  clearPatientFilter(): void {
    this.selectedPatientId = null;
  }

  getFilteredConsultations(): ConsultationResponse[] {
    if (this.selectedPatientId) {
      return this.consultations.filter(
        c => c.appointment.patient.id === this.selectedPatientId
      );
    }
    return this.consultations;
  }

  formatDateTime(dateTime: string): string {
    return new Date(dateTime).toLocaleString();
  }

  getAppointmentDisplay(appointment: AppointmentResponse): string {
    return `${appointment.patient.name} - ${appointment.doctor.name} (${this.formatDateTime(appointment.appointmentTime)})`;
  }
}

// Made with Bob
