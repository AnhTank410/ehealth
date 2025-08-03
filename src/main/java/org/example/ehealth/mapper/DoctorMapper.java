package org.example.ehealth.mapper;

import org.aspectj.lang.reflect.DeclareParents;
import org.example.ehealth.dto.request.DoctorRequest;
import org.example.ehealth.dto.response.DoctorResponse;
import org.example.ehealth.entities.Doctor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring",uses = {UserMapper.class, EmployessMapper.class})
public interface DoctorMapper {
    Doctor toDoctor(DoctorRequest doctorRequest);
    DoctorResponse toDoctorResponse(Doctor doctor);
}
