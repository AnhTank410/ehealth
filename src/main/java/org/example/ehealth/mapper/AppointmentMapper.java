package org.example.ehealth.mapper;

import org.example.ehealth.dto.request.AppoimentRequest;
import org.example.ehealth.dto.response.AppointmentResponse;
import org.example.ehealth.entities.Appointment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {
    Appointment toAppointment(AppoimentRequest appoimentRequest);
    @Mapping(source = "doctor.id", target = "doctorId")
    @Mapping(source = "patient.id", target = "patientId")
    AppointmentResponse toAppointmentResponse(Appointment appointment);
}
