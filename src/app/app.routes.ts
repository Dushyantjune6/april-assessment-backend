import { Routes } from '@angular/router';
import { PatientComponent } from './components/patient/patient';
import { AppointmentComponent } from './components/appointment/appointment';
import { ConsultationComponent } from './components/consultation/consultation';

export const routes: Routes = [
  { path: '', redirectTo: '/patients', pathMatch: 'full' },
  { path: 'patients', component: PatientComponent },
  { path: 'appointments', component: AppointmentComponent },
  { path: 'consultations', component: ConsultationComponent }
];

// Made with Bob
