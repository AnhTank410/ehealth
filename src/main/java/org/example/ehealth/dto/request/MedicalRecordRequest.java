package org.example.ehealth.dto.request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MedicalRecordRequest {
    private Long patientId;
    private Long doctorId;
    private Long appointmentId;
    private String symptom;
    private String diagnosis;
    private String prescription;
    private String notes;
    private int status;
}
