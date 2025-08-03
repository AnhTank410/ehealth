package org.example.ehealth.component;

import org.example.ehealth.dto.response.RolesResponse;
import org.example.ehealth.entities.Roles;
import org.example.ehealth.enums.RolesEnums;
import org.example.ehealth.reponsitory.RolesRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    private final RolesRepository rolesRepository;
    public void run(final String... args) throws Exception {
        for (RolesEnums role : RolesEnums.values()) {
            if (!rolesRepository.existsByName(role.name())){
                Roles roles = new Roles(role.name());
                rolesRepository.save(roles);
            }
        }
    }
    public DataInitializer(RolesRepository rolesRepository) {
        this.rolesRepository = rolesRepository;
    }
}
