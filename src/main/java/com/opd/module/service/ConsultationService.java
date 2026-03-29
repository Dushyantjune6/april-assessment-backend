package com.opd.module.service;

import java.util.List;

import com.opd.module.dto.ConsultationRequestDTO;
import com.opd.module.dto.ConsultationResponseDTO;

public interface ConsultationService {
    ConsultationResponseDTO createConsultation(ConsultationRequestDTO requestDTO);

    ConsultationResponseDTO getConsultationById(Long id);

    List<ConsultationResponseDTO> getAllConsultations();

    ConsultationResponseDTO updateConsultation(Long id, ConsultationRequestDTO requestDTO);

    void deleteConsultation(Long id);

    ConsultationResponseDTO getConsultationByAppointmentId(Long appointmentId);
}

