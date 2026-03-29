package com.opd.module.service;

import java.util.List;

import com.opd.module.dto.PatientRequestDTO;
import com.opd.module.dto.PatientResponseDTO;

public interface PatientService {

    PatientResponseDTO createPatient(PatientRequestDTO requestDTO);

    PatientResponseDTO getPatientById(Long id);

    List<PatientResponseDTO> getAllPatients();

    PatientResponseDTO updatePatient(Long id, PatientRequestDTO requestDTO);

    void deletePatient(Long id);

    List<PatientResponseDTO> searchPatientsByName(String name);
}

