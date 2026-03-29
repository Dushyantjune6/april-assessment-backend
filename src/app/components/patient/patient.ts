import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { PatientService } from '../../services/patient.service';
import { PatientRequest, PatientResponse } from '../../models/patient.model';

@Component({
  selector: 'app-patient',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './patient.html',
  styleUrl: './patient.css'
})
export class PatientComponent implements OnInit {
  patients: PatientResponse[] = [];
  searchTerm: string = '';
  showForm: boolean = false;
  isEditMode: boolean = false;
  editingPatientId: number | null = null;

  patient: PatientRequest = {
    name: '',
    gender: 'Male',
    age: 0,
    phone: ''
  };

  constructor(private patientService: PatientService) {
    console.log('PatientComponent constructor called');
  }

  ngOnInit(): void {
    console.log('PatientComponent ngOnInit called');
    this.loadPatients();
  }

  loadPatients(): void {
    this.searchTerm = '';
    console.log('Loading patients... API URL:', '/api/patients');

    this.patientService.getAllPatients().subscribe({
      next: (data) => {
        console.log('Patients loaded successfully. Count:', data.length, 'Data:', data);
        this.patients = data;
        console.log('this.patients after assignment:', this.patients);
        console.log('this.patients.length:', this.patients.length);
        
        // Force change detection
        setTimeout(() => {
          console.log('After timeout - this.patients.length:', this.patients.length);
        }, 100);
      },
      error: (error) => {
        console.error('Error loading patients:', error);
        console.error('Error details:', error.message, error.status);
        alert('Failed to load patients. Please ensure:\n1. Backend is running on http://localhost:8080\n2. Angular dev server was started with: ng serve\n3. Check browser console for CORS errors');
      }
    });
  }

  searchPatients(): void {
    console.log('Search called with term:', this.searchTerm);
    if (this.searchTerm.trim()) {
      this.patientService.searchPatientsByName(this.searchTerm).subscribe({
        next: (data) => {
          console.log('Search results:', data);
          this.patients = data;
        },
        error: (error) => {
          console.error('Error searching patients:', error);
          alert('Failed to search patients');
        }
      });
    } else {
      this.loadPatients();
    }
  }

  toggleForm(): void {
    this.showForm = !this.showForm;
    if (!this.showForm) {
      this.resetForm();
    }
  }

  resetForm(): void {
    this.patient = {
      name: '',
      gender: 'Male',
      age: 0,
      phone: ''
    };
    this.isEditMode = false;
    this.editingPatientId = null;
  }

  savePatient(): void {
    if (this.isEditMode && this.editingPatientId) {
      this.patientService.updatePatient(this.editingPatientId, this.patient).subscribe({
        next: () => {
          alert('Patient updated successfully');
          this.resetForm();
          this.showForm = false;
          this.loadPatients();
        },
        error: (error) => {
          console.error('Error updating patient:', error);
          alert('Failed to update patient');
        }
      });
    } else {
      this.patientService.createPatient(this.patient).subscribe({
        next: () => {
          alert('Patient registered successfully');
          this.resetForm();
          this.showForm = false;
          this.loadPatients();
        },
        error: (error) => {
          console.error('Error creating patient:', error);
          alert('Failed to register patient');
        }
      });
    }
  }

  editPatient(patient: PatientResponse): void {
    this.isEditMode = true;
    this.editingPatientId = patient.id;
    this.patient = {
      name: patient.name,
      gender: patient.gender,
      age: patient.age,
      phone: patient.phone
    };
    this.showForm = true;
  }

  deletePatient(id: number): void {
    if (confirm('Are you sure you want to delete this patient?')) {
      this.patientService.deletePatient(id).subscribe({
        next: () => {
          alert('Patient deleted successfully');
          this.loadPatients();
        },
        error: (error) => {
          console.error('Error deleting patient:', error);
          alert('Failed to delete patient');
        }
      });
    }
  }
}