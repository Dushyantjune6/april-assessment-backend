package com.opd.module.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConsultationResponseDTO {

    private Long id;
    private AppointmentResponseDTO appointment;
    private String bloodPressure;
    private Double temperature;
    private String notes;
}

