package org.example.ehealth.service;

import org.example.ehealth.dto.request.EmployessRequest;
import org.example.ehealth.dto.response.EmployessResponse;
import org.example.ehealth.entities.Employess;
import org.example.ehealth.entities.Roles;
import org.example.ehealth.entities.Users;
import org.example.ehealth.exception.AppException;
import org.example.ehealth.exception.ErrorCode;
import org.example.ehealth.mapper.EmployessMapper;
import org.example.ehealth.mapper.UserMapper;
import org.example.ehealth.reponsitory.EmployessRepository;
import org.example.ehealth.reponsitory.RolesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployessService {
    @Autowired
    private EmployessRepository employessRepository;
    @Autowired
    private EmployessMapper employessMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private RolesRepository rolesRepository;

    public EmployessResponse createEmployess(EmployessRequest employessRequest) {
        Users users = userMapper.toUsers(employessRequest.getUser());
        users.setPassword(passwordEncoder.encode(users.getPassword()));
        Roles roles = rolesRepository.findByName(employessRequest.getUser().getRole());
        users.setRoles(roles);

        Employess employess = employessMapper.toEmployess(employessRequest);
        users.setEmployess(employess);
        employess.setUsers(users);
        employessRepository.save(employess);
        return employessMapper.toEmployessResponse(employess);
    }
    public EmployessResponse updateEmployess(Long id, EmployessRequest employessRequest) {
        Employess employess = employessRepository.findById(id).orElseThrow(
                () -> new AppException(ErrorCode.USER_NOT_FOUND)
        );
        Users users = employess.getUsers();
        if(employessRequest.getUser().getUsername()!=null) users.setUsername(employessRequest.getUser().getUsername());
        if(employessRequest.getUser().getUsername()!=null) users.setPhone(employessRequest.getUser().getPhone());
        if(employessRequest.getUser().getUsername()!=null) users.setEmail(employessRequest.getUser().getEmail());
        if(employessRequest.getUser().getUsername()!=null) users.setPassword(passwordEncoder.encode(employessRequest.getUser().getPassword()));

        if(employessRequest.getName()!=null) {
            employess.setName(employessRequest.getName());
        }
        if(employessRequest.getAddress()!=null) employess.setAddress(employessRequest.getAddress());
        employessRepository.save(employess);
        return employessMapper.toEmployessResponse(employess);
    }
    public EmployessResponse getEmployess(Long id) {
        return employessMapper.toEmployessResponse(employessRepository.findByUsers_Id(id));
    }
    public List<EmployessResponse> getAllEmployess() {
        return employessRepository.findAll().stream()
                .map(employessMapper::toEmployessResponse)
                .collect(Collectors.toList());
    }
    public void deleteEmployess(Long id) {
        if(employessRepository.existsById(id)) {
            employessRepository.deleteById(id);
        }else {
            throw new AppException(ErrorCode.USER_NOT_FOUND);
        }
    }

    public EmployessResponse getEmployessByEmployessId(Long id) {
        return employessMapper.toEmployessResponse(employessRepository.findById(id).orElseThrow(
                () -> new AppException(ErrorCode.NOT_FOUND))
        );
    }


}
