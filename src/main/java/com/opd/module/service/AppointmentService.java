package com.opd.module.service;

import java.util.List;

import com.opd.module.dto.AppointmentRequestDTO;
import com.opd.module.dto.AppointmentResponseDTO;

public interface AppointmentService {
    AppointmentResponseDTO createAppointment(AppointmentRequestDTO requestDTO);

    AppointmentResponseDTO getAppointmentById(Long id);

    List<AppointmentResponseDTO> getAllAppointments();

    AppointmentResponseDTO updateAppointment(Long id, AppointmentRequestDTO requestDTO);

    void deleteAppointment(Long id);

    List<AppointmentResponseDTO> getAppointmentsByPatientId(Long patientId);

    List<AppointmentResponseDTO> getAppointmentsByDoctorId(Long doctorId);

    AppointmentResponseDTO markAppointmentAsCompleted(Long id);
}

