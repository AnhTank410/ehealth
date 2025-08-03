package org.example.ehealth.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PatientRequest {
    private UserRequest user;
    private String name;
    private String gender;
    private String address;
    private int age;
}
