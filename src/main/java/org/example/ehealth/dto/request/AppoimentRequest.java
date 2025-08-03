package org.example.ehealth.dto.request;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class AppoimentRequest {
    private LocalDateTime intime;
    private LocalDateTime outtime;
    private Long doctorId;
    private Long patientId;
    private String reason;
    private int status;
}
