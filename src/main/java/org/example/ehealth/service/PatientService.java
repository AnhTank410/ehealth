package org.example.ehealth.service;

import lombok.extern.slf4j.Slf4j;
import org.example.ehealth.dto.request.PatientRequest;
import org.example.ehealth.dto.response.PatientResponse;
import org.example.ehealth.entities.Patient;
import org.example.ehealth.entities.Users;
import org.example.ehealth.mapper.PatientMapper;
import org.example.ehealth.reponsitory.PatientReponsitory;
import org.springframework.beans.factory.annotation.Autowired;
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
    private UsersService usersService;
    @Autowired
    private PatientMapper patientMapper;


    public PatientResponse createPatient(PatientRequest request) throws ParseException {
            Users users = usersService.creatUsers(request.getUser());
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
        Patient patient = patientReponsitory.findByUsers_Id(id);
        usersService.updateUsers(id, patientRequest.getUser());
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
        usersService.deleteUser(id);
    }
}
