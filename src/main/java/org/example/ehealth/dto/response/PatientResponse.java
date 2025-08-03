package org.example.ehealth.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PatientResponse {
    private String name;
    private String gender;
    private int age;
    private String address;
}
