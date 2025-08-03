package org.example.ehealth.mapper;

import org.example.ehealth.dto.request.EmployessRequest;
import org.example.ehealth.dto.response.EmployessResponse;
import org.example.ehealth.entities.Employess;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring",uses = {UserMapper.class})
public interface EmployessMapper {
    Employess toEmployess(EmployessRequest employessRequest);
    @Mapping(source = "users", target = "userResponse")
    EmployessResponse toEmployessResponse(Employess employess);
}
