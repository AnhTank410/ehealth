package org.example.ehealth.service;

import org.example.ehealth.dto.request.DoctorRequest;
import org.example.ehealth.dto.response.DoctorResponse;
import org.example.ehealth.entities.*;
import org.example.ehealth.exception.AppException;
import org.example.ehealth.exception.ErrorCode;
import org.example.ehealth.mapper.DoctorMapper;
import org.example.ehealth.mapper.UserMapper;
import org.example.ehealth.reponsitory.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DoctorService {
    @Autowired
    private DoctorReponsitory doctorReponsitory;
    @Autowired
    private DoctorMapper doctorMapper;
    @Autowired
    private DepartmentReponsitory departmentReponsitory;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private RolesRepository rolesRepository;
    @Autowired
    private UserMapper userMapper;


    public DoctorResponse getDoctor(Long id) {
        Doctor doctor = doctorReponsitory.findById(id).orElseThrow(
                () -> new AppException(ErrorCode.USER_NOT_FOUND)
        );
        return doctorMapper.toDoctorResponse(doctor);
    }
    @Transactional
    public DoctorResponse createDoctor(DoctorRequest doctorRequest) {
        //user
        Users users = userMapper.toUsers(doctorRequest.getEmployess().getUser());
        users.setPassword(passwordEncoder.encode(doctorRequest.getEmployess().getUser().getPassword()));
        if(doctorRequest.getEmployess().getUser().getRole()!=null){
            Roles roles = rolesRepository.findByName(doctorRequest.getEmployess().getUser().getRole());
            users.setRoles(roles);
        }
        //employess
        Employess employess = new Employess();
        employess.setName(doctorRequest.getEmployess().getName());
        employess.setAddress(doctorRequest.getEmployess().getAddress());
        employess.setUsers(users);
        users.setEmployess(employess);
        //doctor
        Doctor doctor = doctorMapper.toDoctor(doctorRequest);
        Department department = departmentReponsitory.findByName(doctorRequest.getDepartmentDTO().getName());
        doctor.setDepartment(department);
        doctor.setEmployess(employess);
        employess.setDoctor(doctor);
        doctorReponsitory.save(doctor);

        return doctorMapper.toDoctorResponse(doctor);
    }

    public DoctorResponse updateDoctor(Long id, DoctorRequest doctorRequest) {
        Doctor doctor = doctorReponsitory.findById(id).orElseThrow(
                () -> new AppException(ErrorCode.USER_NOT_FOUND)
        );
        Employess employess = doctor.getEmployess();
        if(employess != null) {
            if(doctorRequest.getEmployess().getName()!=null) employess.setName(doctorRequest.getEmployess().getName());
            if(doctorRequest.getEmployess().getAddress()!=null)employess.setAddress(doctorRequest.getEmployess().getAddress());
        }
        Users users = employess.getUsers();
        if(users != null) {
            if(doctorRequest.getEmployess().getUser().getUsername()!=null) users.setUsername(doctorRequest.getEmployess().getUser().getUsername());
            if(doctorRequest.getEmployess().getUser().getPhone()!=null) users.setPhone(doctorRequest.getEmployess().getUser().getPhone());
            if(doctorRequest.getEmployess().getUser().getEmail()!=null)users.setEmail(doctorRequest.getEmployess().getUser().getEmail());
            if(doctorRequest.getEmployess().getUser().getPassword()!=null) users.setPassword(passwordEncoder.encode(doctorRequest.getEmployess().getUser().getPassword()));
        }
        doctorReponsitory.save(doctor);
        return doctorMapper.toDoctorResponse(doctor);
    }
    public void deleteDoctor(Long id) {
        if (departmentReponsitory.findById(id).isPresent()) {
            doctorReponsitory.deleteById(id);
        }else {
            throw new AppException(ErrorCode.USER_NOT_FOUND);
        }
    }

    public List<DoctorResponse> getAllDoctors() {
        return doctorReponsitory.findAll().stream()
                .map(doctorMapper::toDoctorResponse)
                .collect(Collectors.toList());
    }
}
