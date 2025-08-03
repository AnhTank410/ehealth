package org.example.ehealth.service;

import org.example.ehealth.dto.request.EmployessRequest;
import org.example.ehealth.dto.response.EmployessResponse;
import org.example.ehealth.entities.Employess;
import org.example.ehealth.entities.Users;
import org.example.ehealth.exception.AppException;
import org.example.ehealth.exception.ErrorCode;
import org.example.ehealth.mapper.EmployessMapper;
import org.example.ehealth.reponsitory.EmployessRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployessService {
    @Autowired
    private EmployessRepository employessRepository;
    @Autowired
    private UsersService usersService;
    @Autowired
    private EmployessMapper employessMapper;

    public Employess createEmployess(EmployessRequest employessRequest) {
        Users users = usersService.creatUsers(employessRequest.getUser());
        Employess employess = employessMapper.toEmployess(employessRequest);
        users.setEmployess(employess);
        employess.setUsers(users);
        return employessRepository.save(employess);
    }
    public Employess updateEmployess(Long id, EmployessRequest employessRequest) {
        usersService.updateUsers(id, employessRequest.getUser());
        Employess employess = employessRepository.findByUsers_Id(id);
        if(employessRequest.getName()!=null) {
            employess.setName(employessRequest.getName());
        }
        if(employessRequest.getAddress()!=null) employess.setAddress(employessRequest.getAddress());
        return employessRepository.save(employess);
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
        usersService.deleteUser(id);
    }
    public EmployessResponse getEmployessByEmployessId(Long id) {
        return employessMapper.toEmployessResponse(employessRepository.findById(id).orElseThrow(
                () -> new AppException(ErrorCode.NOT_FOUND))
        );
    }
    public EmployessResponse employessMap(Employess employess) {
        return employessMapper.toEmployessResponse(employess);
    }

}
