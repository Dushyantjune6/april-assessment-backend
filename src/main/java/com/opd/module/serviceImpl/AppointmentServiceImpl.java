package com.opd.module.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.opd.module.dto.AppointmentRequestDTO;
import com.opd.module.dto.AppointmentResponseDTO;
import com.opd.module.dto.DoctorResponseDTO;
import com.opd.module.dto.PatientResponseDTO;
import com.opd.module.entity.Appointment;
import com.opd.module.entity.Doctor;
import com.opd.module.entity.Patient;
import com.opd.module.exception.ResourceNotFoundException;
import com.opd.module.repository.AppointmentRepository;
import com.opd.module.repository.DoctorRepository;
import com.opd.module.repository.PatientRepository;
import com.opd.module.service.AppointmentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    @Override
    public AppointmentResponseDTO createAppointment(AppointmentRequestDTO requestDTO) {
        Patient patient = patientRepository.findById(requestDTO.getPatientId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Patient not found with id: " + requestDTO.getPatientId()));

        Doctor doctor = doctorRepository.findById(requestDTO.getDoctorId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Doctor not found with id: " + requestDTO.getDoctorId()));

        Appointment appointment = Appointment.builder()
                .patient(patient)
                .doctor(doctor)
                .appointmentTime(requestDTO.getAppointmentTime())
                .completed(false)
                .build();

        Appointment savedAppointment = appointmentRepository.save(appointment);
        return mapToResponseDTO(savedAppointment);
    }

    @Override
    @Transactional(readOnly = true)
    public AppointmentResponseDTO getAppointmentById(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with id: " + id));
        return mapToResponseDTO(appointment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentResponseDTO> getAllAppointments() {
        return appointmentRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AppointmentResponseDTO updateAppointment(Long id, AppointmentRequestDTO requestDTO) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with id: " + id));

        Patient patient = patientRepository.findById(requestDTO.getPatientId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Patient not found with id: " + requestDTO.getPatientId()));

        Doctor doctor = doctorRepository.findById(requestDTO.getDoctorId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Doctor not found with id: " + requestDTO.getDoctorId()));

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentTime(requestDTO.getAppointmentTime());

        Appointment updatedAppointment = appointmentRepository.save(appointment);
        return mapToResponseDTO(updatedAppointment);
    }

    @Override
    public void deleteAppointment(Long id) {
        if (!appointmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Appointment not found with id: " + id);
        }
        appointmentRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentResponseDTO> getAppointmentsByPatientId(Long patientId) {
        if (!patientRepository.existsById(patientId)) {
            throw new ResourceNotFoundException("Patient not found with id: " + patientId);
        }
        return appointmentRepository.findAll().stream()
                .filter(appointment -> appointment.getPatient().getId().equals(patientId))
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentResponseDTO> getAppointmentsByDoctorId(Long doctorId) {
        if (!doctorRepository.existsById(doctorId)) {
            throw new ResourceNotFoundException("Doctor not found with id: " + doctorId);
        }
        return appointmentRepository.findAll().stream()
                .filter(appointment -> appointment.getDoctor().getId().equals(doctorId))
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AppointmentResponseDTO markAppointmentAsCompleted(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with id: " + id));

        appointment.setCompleted(true);
        Appointment updatedAppointment = appointmentRepository.save(appointment);
        return mapToResponseDTO(updatedAppointment);
    }

    private AppointmentResponseDTO mapToResponseDTO(Appointment appointment) {
        PatientResponseDTO patientDTO = PatientResponseDTO.builder()
                .id(appointment.getPatient().getId())
                .name(appointment.getPatient().getName())
                .gender(appointment.getPatient().getGender())
                .age(appointment.getPatient().getAge())
                .phone(appointment.getPatient().getPhone())
                .build();

        DoctorResponseDTO doctorDTO = DoctorResponseDTO.builder()
                .id(appointment.getDoctor().getId())
                .name(appointment.getDoctor().getName())
                .specialization(appointment.getDoctor().getSpecialization())
                .build();

        return AppointmentResponseDTO.builder()
                .id(appointment.getId())
                .patient(patientDTO)
                .doctor(doctorDTO)
                .appointmentTime(appointment.getAppointmentTime())
                .completed(appointment.isCompleted())
                .build();
    }
}

