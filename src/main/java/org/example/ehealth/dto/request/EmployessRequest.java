package org.example.ehealth.dto.request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EmployessRequest {
    private UserRequest user;
    private String name;
    private String address;
}
