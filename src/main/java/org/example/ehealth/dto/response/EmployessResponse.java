package org.example.ehealth.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EmployessResponse {
    private UserResponse userResponse;
    private String name;
    private String address;
}
