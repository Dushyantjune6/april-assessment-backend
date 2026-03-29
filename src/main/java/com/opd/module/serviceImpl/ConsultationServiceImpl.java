package com.opd.module.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.opd.module.dto.AppointmentResponseDTO;
import com.opd.module.dto.ConsultationRequestDTO;
import com.opd.module.dto.ConsultationResponseDTO;
import com.opd.module.dto.DoctorResponseDTO;
import com.opd.module.dto.PatientResponseDTO;
import com.opd.module.entity.Appointment;
import com.opd.module.entity.Consultation;
import com.opd.module.exception.InvalidRequestException;
import com.opd.module.exception.ResourceNotFoundException;
import com.opd.module.repository.AppointmentRepository;
import com.opd.module.repository.ConsultationRepository;
import com.opd.module.service.ConsultationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ConsultationServiceImpl implements ConsultationService {

        private final ConsultationRepository consultationRepository;
        private final AppointmentRepository appointmentRepository;

        @Override
        public ConsultationResponseDTO createConsultation(ConsultationRequestDTO requestDTO) {
                // AOP handles validation: ConsultationValidationAspect checks if consultation
                // already exists
                Appointment appointment = appointmentRepository.findById(requestDTO.getAppointmentId())
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Appointment not found with id: " + requestDTO.getAppointmentId()));

                Consultation consultation = Consultation.builder()
                                .appointment(appointment)
                                .bloodPressure(requestDTO.getBloodPressure())
                                .temperature(requestDTO.getTemperature())
                                .notes(requestDTO.getNotes())
                                .build();

                Consultation savedConsultation = consultationRepository.save(consultation);
                return mapToResponseDTO(savedConsultation);
        }

        @Override
        @Transactional(readOnly = true)
        public ConsultationResponseDTO getConsultationById(Long id) {
                Consultation consultation = consultationRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Consultation not found with id: " + id));
                return mapToResponseDTO(consultation);
        }

        @Override
        @Transactional(readOnly = true)
        public List<ConsultationResponseDTO> getAllConsultations() {
                return consultationRepository.findAll().stream()
                                .map(this::mapToResponseDTO)
                                .collect(Collectors.toList());
        }

        @Override
        public ConsultationResponseDTO updateConsultation(Long id, ConsultationRequestDTO requestDTO) {
                Consultation consultation = consultationRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Consultation not found with id: " + id));

                Appointment appointment = appointmentRepository.findById(requestDTO.getAppointmentId())
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Appointment not found with id: " + requestDTO.getAppointmentId()));

                consultation.setAppointment(appointment);
                consultation.setBloodPressure(requestDTO.getBloodPressure());
                consultation.setTemperature(requestDTO.getTemperature());
                consultation.setNotes(requestDTO.getNotes());

                Consultation updatedConsultation = consultationRepository.save(consultation);
                return mapToResponseDTO(updatedConsultation);
        }

        @Override
        public void deleteConsultation(Long id) {
                if (!consultationRepository.existsById(id)) {
                        throw new ResourceNotFoundException("Consultation not found with id: " + id);
                }
                consultationRepository.deleteById(id);
        }

        @Override
        @Transactional(readOnly = true)
        public ConsultationResponseDTO getConsultationByAppointmentId(Long appointmentId) {
                if (!appointmentRepository.existsById(appointmentId)) {
                        throw new ResourceNotFoundException("Appointment not found with id: " + appointmentId);
                }

                Consultation consultation = consultationRepository.findAll().stream()
                                .filter(c -> c.getAppointment().getId().equals(appointmentId))
                                .findFirst()
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Consultation not found for appointment id: " + appointmentId));

                return mapToResponseDTO(consultation);
        }

        private ConsultationResponseDTO mapToResponseDTO(Consultation consultation) {
                Appointment appointment = consultation.getAppointment();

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

                AppointmentResponseDTO appointmentDTO = AppointmentResponseDTO.builder()
                                .id(appointment.getId())
                                .patient(patientDTO)
                                .doctor(doctorDTO)
                                .appointmentTime(appointment.getAppointmentTime())
                                .completed(appointment.isCompleted())
                                .build();

                return ConsultationResponseDTO.builder()
                                .id(consultation.getId())
                                .appointment(appointmentDTO)
                                .bloodPressure(consultation.getBloodPressure())
                                .temperature(consultation.getTemperature())
                                .notes(consultation.getNotes())
                                .build();
        }
}

