package org.example.ehealth.reponsitory;

import org.example.ehealth.dto.response.MedicalRecordResponse;
import org.example.ehealth.entities.MedicalRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {
    List<MedicalRecord> findAllByPatient_Id(Long patientId);
}
