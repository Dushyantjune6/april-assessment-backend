package com.opd.module.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConsultationRequestDTO {

    @NotNull(message = "Appointment ID is required")
    private Long appointmentId;

    private String bloodPressure;
    private Double temperature;
    private String notes;
}

