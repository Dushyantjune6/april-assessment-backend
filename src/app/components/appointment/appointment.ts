import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AppointmentService } from '../../services/appointment.service';
import { PatientService } from '../../services/patient.service';
import { DoctorService } from '../../services/doctor.service';
import { AppointmentRequest, AppointmentResponse } from '../../models/appointment.model';
import { PatientResponse } from '../../models/patient.model';
import { DoctorResponse } from '../../models/doctor.model';

@Component({
  selector: 'app-appointment',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './appointment.html',
  styleUrl: './appointment.css'
})
export class AppointmentComponent implements OnInit {
  appointments: AppointmentResponse[] = [];
  patients: PatientResponse[] = [];
  doctors: DoctorResponse[] = [];
  showForm: boolean = false;
  isEditMode: boolean = false;
  editingAppointmentId: number | null = null;

  appointment: AppointmentRequest = {
    patientId: 0,
    doctorId: 0,
    appointmentTime: ''
  };

  constructor(
    private appointmentService: AppointmentService,
    private patientService: PatientService,
    private doctorService: DoctorService
  ) { }

  ngOnInit(): void {
    this.loadAppointments();
    this.loadPatients();
    this.loadDoctors();
  }

  loadAppointments(): void {
    this.appointmentService.getAllAppointments().subscribe({
      next: (data) => {
        this.appointments = data;
      },
      error: (error) => {
        console.error('Error loading appointments:', error);
        alert('Failed to load appointments');
      }
    });
  }

  loadPatients(): void {
    this.patientService.getAllPatients().subscribe({
      next: (data) => {
        this.patients = data;
      },
      error: (error) => {
        console.error('Error loading patients:', error);
      }
    });
  }

  loadDoctors(): void {
    this.doctorService.getAllDoctors().subscribe({
      next: (data) => {
        this.doctors = data;
      },
      error: (error) => {
        console.error('Error loading doctors:', error);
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
    this.appointment = {
      patientId: 0,
      doctorId: 0,
      appointmentTime: ''
    };
    this.isEditMode = false;
    this.editingAppointmentId = null;
  }

  saveAppointment(): void {
    // Convert datetime-local to ISO format
    const appointmentData = {
      ...this.appointment,
      appointmentTime: new Date(this.appointment.appointmentTime).toISOString()
    };

    if (this.isEditMode && this.editingAppointmentId) {
      this.appointmentService.updateAppointment(this.editingAppointmentId, appointmentData).subscribe({
        next: () => {
          alert('Appointment updated successfully');
          this.resetForm();
          this.showForm = false;
          this.loadAppointments();
        },
        error: (error) => {
          console.error('Error updating appointment:', error);
          alert('Failed to update appointment');
        }
      });
    } else {
      this.appointmentService.createAppointment(appointmentData).subscribe({
        next: () => {
          alert('Appointment booked successfully');
          this.resetForm();
          this.showForm = false;
          this.loadAppointments();
        },
        error: (error) => {
          console.error('Error creating appointment:', error);
          alert('Failed to book appointment');
        }
      });
    }
  }

  editAppointment(appointment: AppointmentResponse): void {
    this.isEditMode = true;
    this.editingAppointmentId = appointment.id;
    
    // Convert ISO date to datetime-local format
    const date = new Date(appointment.appointmentTime);
    const localDateTime = new Date(date.getTime() - date.getTimezoneOffset() * 60000)
      .toISOString()
      .slice(0, 16);
    
    this.appointment = {
      patientId: appointment.patient.id,
      doctorId: appointment.doctor.id,
      appointmentTime: localDateTime
    };
    this.showForm = true;
  }

  deleteAppointment(id: number): void {
    if (confirm('Are you sure you want to delete this appointment?')) {
      this.appointmentService.deleteAppointment(id).subscribe({
        next: () => {
          alert('Appointment deleted successfully');
          this.loadAppointments();
        },
        error: (error) => {
          console.error('Error deleting appointment:', error);
          alert('Failed to delete appointment');
        }
      });
    }
  }

  markAsCompleted(id: number): void {
    this.appointmentService.markAppointmentAsCompleted(id).subscribe({
      next: () => {
        alert('Appointment marked as completed');
        this.loadAppointments();
      },
      error: (error) => {
        console.error('Error marking appointment as completed:', error);
        alert('Failed to mark appointment as completed');
      }
    });
  }

  formatDateTime(dateTime: string): string {
    return new Date(dateTime).toLocaleString();
  }

  getTodayAppointments(): AppointmentResponse[] {
    const today = new Date();
    today.setHours(0, 0, 0, 0);
    const tomorrow = new Date(today);
    tomorrow.setDate(tomorrow.getDate() + 1);

    return this.appointments.filter(apt => {
      const aptDate = new Date(apt.appointmentTime);
      return aptDate >= today && aptDate < tomorrow;
    });
  }
}

// Made with Bob
