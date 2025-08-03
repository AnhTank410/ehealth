package org.example.ehealth.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MedicalRecordResponse {
    private Long id;
    private Long patientId;
    private Long doctorId;
    private Long appointmentId;
    private String symptom;
    private String diagnosis;
    private String prescription;
    private String notes;
    private int status;
}
