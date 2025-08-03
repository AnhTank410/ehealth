package org.example.ehealth.reponsitory;

import org.example.ehealth.entities.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RolesRepository extends JpaRepository<Roles, Integer> {
    Roles findByName(String name);
    boolean existsByName(String name);
}
