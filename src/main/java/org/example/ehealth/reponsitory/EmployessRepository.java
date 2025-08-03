package org.example.ehealth.reponsitory;

import org.example.ehealth.entities.Employess;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployessRepository extends JpaRepository<Employess,Long> {
    Employess findByUsers_Id(Long usersId);
}
