package org.example.ehealth.service;

import org.example.ehealth.dto.request.RolesRequest;
import org.example.ehealth.dto.response.RolesResponse;
import org.example.ehealth.entities.Roles;
import org.example.ehealth.reponsitory.RolesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RolesService {
    @Autowired
    private RolesRepository rolesRepository;
    public RolesResponse createRole(RolesRequest rolesRequest) {
        Roles roles = new Roles();
        roles.setName(rolesRequest.getName());
        rolesRepository.save(roles);
        return RolesResponse.builder()
                .name(roles.getName()).build();
    }
    public void deleteRole(RolesRequest rolesRequest) {
        Roles roles = rolesRepository.findByName(rolesRequest.getName());
        rolesRepository.delete(roles);
    }

}
