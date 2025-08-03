package org.example.ehealth.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder

public class UserResponse {
    private Long id;
    private String username;
    private String email;
//    private String roles;
    private String phone;
}
