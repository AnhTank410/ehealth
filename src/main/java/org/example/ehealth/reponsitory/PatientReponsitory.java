package org.example.ehealth.reponsitory;

import org.example.ehealth.entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientReponsitory extends JpaRepository<Patient, Long> {
    Patient findByUsers_Id(Long userId);
}
