package com.opd.module.service;

import java.util.List;

import com.opd.module.dto.DoctorRequestDTO;
import com.opd.module.dto.DoctorResponseDTO;

public interface DoctorService {
    DoctorResponseDTO createDoctor(DoctorRequestDTO requestDTO);

    DoctorResponseDTO getDoctorById(Long id);

    List<DoctorResponseDTO> getAllDoctors();

    DoctorResponseDTO updateDoctor(Long id, DoctorRequestDTO requestDTO);

    void deleteDoctor(Long id);

    List<DoctorResponseDTO> searchDoctorsBySpecialization(String specialization);
}

