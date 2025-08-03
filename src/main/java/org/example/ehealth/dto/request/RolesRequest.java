package org.example.ehealth.dto.request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RolesRequest {
    private String name;
}
