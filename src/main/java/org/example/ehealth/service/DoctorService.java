package org.example.ehealth.service;

import org.example.ehealth.dto.request.DoctorRequest;
import org.example.ehealth.dto.response.DoctorResponse;
import org.example.ehealth.entities.Department;
import org.example.ehealth.entities.Doctor;
import org.example.ehealth.entities.Employess;
import org.example.ehealth.exception.AppException;
import org.example.ehealth.exception.ErrorCode;
import org.example.ehealth.mapper.DoctorMapper;
import org.example.ehealth.reponsitory.*;
import org.springframework.beans.factory.annotation.Autowired;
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
    private EmployessService employessService;
    @Autowired
    private DepartmentReponsitory departmentReponsitory;


    public DoctorResponse getDoctor(Long id) {
        Doctor doctor = doctorReponsitory.findByEmployess_Users_Id(id);
        return doctorMapper.toDoctorResponse(doctor);
    }
    @Transactional
    public DoctorResponse createDoctor(DoctorRequest doctorRequest) {
        Employess employess = employessService.createEmployess(doctorRequest.getEmployess());
        Doctor doctor = doctorMapper.toDoctor(doctorRequest);
        Department department = departmentReponsitory.findByName(doctorRequest.getDepartmentDTO().getName());
        doctor.setDepartment(department);
        doctor.setEmployess(employess);
        employess.setDoctor(doctor);
        doctorReponsitory.save(doctor);
        return doctorMapper.toDoctorResponse(doctor);
    }

    public DoctorResponse updateDoctor(Long id, DoctorRequest doctorRequest) {
        Employess employess = employessService.updateEmployess(id, doctorRequest.getEmployess());
        Doctor doctor = doctorReponsitory.findById(employess.getId()).orElseThrow(
                () -> new AppException(ErrorCode.USER_NOT_FOUND)
        );
        if(doctorRequest.getSpecialization()!=null) doctor.setSpecialization(doctorRequest.getSpecialization());
        if(doctorRequest.getDepartmentDTO()!=null){
            Department department = departmentReponsitory.findByName(doctorRequest.getDepartmentDTO().getName());
            doctor.setDepartment(department);
        }
        doctorReponsitory.save(doctor);
        return doctorMapper.toDoctorResponse(doctor);
    }
    public void deleteDoctor(Long id) {
        employessService.deleteEmployess(id);
    }

    public List<DoctorResponse> getAllDoctors() {
        return doctorReponsitory.findAll().stream()
                .map(doctorMapper::toDoctorResponse)
                .collect(Collectors.toList());
    }
}
