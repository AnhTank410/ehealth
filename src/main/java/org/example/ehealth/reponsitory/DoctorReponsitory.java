package org.example.ehealth.reponsitory;

import org.example.ehealth.entities.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorReponsitory extends JpaRepository<Doctor, Long> {
    Doctor findByEmployess_Users_Id(Long employeesUsersId);
}
