package com.opd.module.aspect;

import com.opd.module.dto.ConsultationRequestDTO;
import com.opd.module.exception.InvalidRequestException;
import com.opd.module.repository.ConsultationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
@Slf4j
public class ConsultationValidationAspect {

    private final ConsultationRepository consultationRepository;

    @Before("execution(* com.opd.module.serviceImpl.ConsultationServiceImpl.createConsultation(..)) && args(requestDTO)")
    public void validateConsultationCreation(JoinPoint joinPoint, ConsultationRequestDTO requestDTO) {
        log.info("AOP: Validating consultation creation for appointment id: {}", requestDTO.getAppointmentId());

        // Check if consultation already exists for this appointment
        boolean consultationExists = consultationRepository.findAll().stream()
                .anyMatch(c -> c.getAppointment().getId().equals(requestDTO.getAppointmentId()));

        if (consultationExists) {
            throw new InvalidRequestException(
                    "Consultation already exists for appointment id: " + requestDTO.getAppointmentId());
        }

        log.info("AOP: Consultation validation passed for appointment id: {}", requestDTO.getAppointmentId());
    }
}

