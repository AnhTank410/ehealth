package org.example.ehealth.dto.response;

import lombok.Builder;
import lombok.Data;
import org.example.ehealth.dto.request.DepartmentDTO;

@Data
@Builder
public class DoctorResponse {
    private EmployessResponse employess;
    private String specialization;
    private DepartmentDTO department;
}
