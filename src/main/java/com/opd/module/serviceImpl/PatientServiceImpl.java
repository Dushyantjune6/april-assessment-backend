package com.opd.module.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.opd.module.dto.PatientRequestDTO;
import com.opd.module.dto.PatientResponseDTO;
import com.opd.module.entity.Patient;
import com.opd.module.exception.ResourceNotFoundException;
import com.opd.module.repository.PatientRepository;
import com.opd.module.service.PatientService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    @Override
    public PatientResponseDTO createPatient(PatientRequestDTO requestDTO) {
        Patient patient = Patient.builder()
                .name(requestDTO.getName())
                .gender(requestDTO.getGender())
                .age(requestDTO.getAge())
                .phone(requestDTO.getPhone())
                .build();

        Patient savedPatient = patientRepository.save(patient);
        return mapToResponseDTO(savedPatient);
    }

    @Override
    @Transactional(readOnly = true)
    public PatientResponseDTO getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
        return mapToResponseDTO(patient);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PatientResponseDTO> getAllPatients() {
        return patientRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PatientResponseDTO updatePatient(Long id, PatientRequestDTO requestDTO) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));

        patient.setName(requestDTO.getName());
        patient.setGender(requestDTO.getGender());
        patient.setAge(requestDTO.getAge());
        patient.setPhone(requestDTO.getPhone());

        Patient updatedPatient = patientRepository.save(patient);
        return mapToResponseDTO(updatedPatient);
    }

    @Override
    public void deletePatient(Long id) {
        if (!patientRepository.existsById(id)) {
            throw new ResourceNotFoundException("Patient not found with id: " + id);
        }
        patientRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PatientResponseDTO> searchPatientsByName(String name) {
        return patientRepository.findAll().stream()
                .filter(patient -> patient.getName().toLowerCase().contains(name.toLowerCase()))
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    private PatientResponseDTO mapToResponseDTO(Patient patient) {
        return PatientResponseDTO.builder()
                .id(patient.getId())
                .name(patient.getName())
                .gender(patient.getGender())
                .age(patient.getAge())
                .phone(patient.getPhone())
                .build();
    }
}

