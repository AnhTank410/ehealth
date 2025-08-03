package org.example.ehealth.reponsitory;

import org.example.ehealth.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentReponsitory extends JpaRepository<Department, Long> {
    Department findByName(String name);
}
