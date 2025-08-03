package org.example.ehealth.mapper;

import org.example.ehealth.dto.request.PatientRequest;
import org.example.ehealth.dto.response.PatientResponse;
import org.example.ehealth.entities.Patient;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PatientMapper {
    Patient toPatient(PatientRequest patientRequest);
    PatientResponse toPatientResponse(Patient patient);
}
