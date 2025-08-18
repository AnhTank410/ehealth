package org.example.ehealth.service;

import lombok.extern.slf4j.Slf4j;
import org.example.ehealth.dto.request.PatientRequest;
import org.example.ehealth.dto.response.PatientResponse;
import org.example.ehealth.entities.Patient;
import org.example.ehealth.entities.Roles;
import org.example.ehealth.entities.Users;
import org.example.ehealth.exception.AppException;
import org.example.ehealth.exception.ErrorCode;
import org.example.ehealth.mapper.PatientMapper;
import org.example.ehealth.mapper.UserMapper;
import org.example.ehealth.reponsitory.PatientReponsitory;
import org.example.ehealth.reponsitory.RolesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class PatientService {
    @Autowired
    private PatientReponsitory patientReponsitory;
    @Autowired
    private PatientMapper patientMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private RolesRepository rolesRepository;


    public PatientResponse createPatient(PatientRequest request)  {
        Users users =userMapper.toUsers(request.getUser());
        users.setPassword(passwordEncoder.encode(request.getUser().getPassword()));
        Roles roles = rolesRepository.findByName(request.getUser().getRole());
        users.setRoles(roles);
        Patient patient = patientMapper.toPatient(request);
        patient.setUsers(users);
        users.setPatient(patient);

        patientReponsitory.save(patient);
        return patientMapper.toPatientResponse(patient);
    }
    public PatientResponse getPatient(Long id) {
        Patient patient = patientReponsitory.findByUsers_Id(id);
        return patientMapper.toPatientResponse(patient);
    }
    public List<PatientResponse> getAllPatients(){
        return patientReponsitory.findAll().stream()
                .map(patientMapper::toPatientResponse)
                .collect(Collectors.toList());
    }
    public PatientResponse updatePatient(Long id,PatientRequest patientRequest){
        Patient patient = patientReponsitory.findById(id).orElseThrow(
                ()-> new AppException(ErrorCode.USER_NOT_FOUND)
        );
        Users users = patient.getUsers();
        if(patientRequest.getUser().getUsername()!=null) users.setUsername(patientRequest.getUser().getUsername());
        if(patientRequest.getUser().getUsername()!=null) users.setPhone(patientRequest.getUser().getPhone());
        if(patientRequest.getUser().getUsername()!=null) users.setEmail(patientRequest.getUser().getEmail());
        if(patientRequest.getUser().getUsername()!=null) users.setPassword(passwordEncoder.encode(patientRequest.getUser().getPassword()));
        if(patientRequest.getName()!=null){
            patient.setName(patientRequest.getName());
        }
        if (patientRequest.getAge() >0){
            patient.setAge(patientRequest.getAge());
        }
        if (patientRequest.getGender()!=null){
            patient.setGender(patientRequest.getGender());
        }
        if (patientRequest.getAddress()!=null){
            patient.setAddress(patientRequest.getAddress());
        }
        patientReponsitory.save(patient);
        return patientMapper.toPatientResponse(patient);
    }
    public void deletePatient(Long id) {
        if(patientReponsitory.existsById(id)){
            patientReponsitory.deleteById(id);
        }else {
            throw new AppException(ErrorCode.USER_NOT_FOUND);
        }
    }
}
