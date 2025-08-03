package org.example.ehealth.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Builder
@Data
public class AppointmentResponse {
    private Long id;
    private LocalDateTime intime;
    private LocalDateTime outtime;
    private Long doctorId;
    private Long patientId;
    private String reason;
    private int status;
}
