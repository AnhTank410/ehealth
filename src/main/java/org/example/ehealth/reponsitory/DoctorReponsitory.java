package org.example.ehealth.reponsitory;

import org.example.ehealth.entities.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DoctorReponsitory extends JpaRepository<Doctor, Long> {
    Optional<Doctor> findByEmployess_Users_Id(Long Users_Id);
}
