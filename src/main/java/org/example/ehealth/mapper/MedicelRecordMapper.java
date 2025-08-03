package org.example.ehealth.mapper;

import org.example.ehealth.dto.request.MedicalRecordRequest;
import org.example.ehealth.dto.response.MedicalRecordResponse;
import org.example.ehealth.entities.MedicalRecord;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MedicelRecordMapper {
    MedicalRecord toMedicalRecord(MedicalRecordRequest medicalRecordRequest);

    @Mapping(source = "patient.id",target = "patientId")
    @Mapping(source = "doctor.id",target = "doctorId")
    @Mapping(source = "appointment.id",target = "appointmentId")
    MedicalRecordResponse toMedicalRecordResponse(MedicalRecord medicalRecord);
}
