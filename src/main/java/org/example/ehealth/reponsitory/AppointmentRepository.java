package org.example.ehealth.reponsitory;

import org.example.ehealth.dto.request.AppoimentRequest;
import org.example.ehealth.dto.response.AppointmentResponse;
import org.example.ehealth.entities.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<AppointmentResponse> findAllByDoctor_Id(Long doctorId);

    List<AppointmentResponse> findAllByPatient_Id(Long patientId);
}
