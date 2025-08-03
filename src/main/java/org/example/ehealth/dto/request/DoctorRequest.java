package org.example.ehealth.dto.request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DoctorRequest {
    private EmployessRequest employess;
    private String specialization;
    //private String department;
    private DepartmentDTO departmentDTO;
}
