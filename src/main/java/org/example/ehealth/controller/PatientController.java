package org.example.ehealth.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.ehealth.dto.request.PatientRequest;
import org.example.ehealth.dto.response.ApiResponse;
import org.example.ehealth.dto.response.PatientResponse;
import org.example.ehealth.service.PatientService;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.List;

@RestController
@RequestMapping("/patient")
@RequiredArgsConstructor
@Slf4j
public class PatientController {
    private final PatientService patientService;
    @PostMapping("/register")
    public ApiResponse<PatientResponse> resigterPatient(@RequestBody PatientRequest patientRequest) throws ParseException {
        return ApiResponse.<PatientResponse>builder()
                .data(patientService.createPatient(patientRequest))
                .build();
    }
    @GetMapping("/info/{id}")
    public ApiResponse<PatientResponse> getPatientInfo(@PathVariable Long id) {
        return ApiResponse.<PatientResponse>builder()
                .data(patientService.getPatient(id)).build();
    }
    @PutMapping("/update/{id}")
    public ApiResponse<PatientResponse> updatePatient(@PathVariable Long id,@RequestBody PatientRequest patientRequest) throws ParseException {
        return ApiResponse.<PatientResponse>builder()
                .data(patientService.updatePatient(id,patientRequest)).build();
    }
    @DeleteMapping("/delete/{id}")
    public ApiResponse<String> deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        return ApiResponse.<String>builder().data("success").build();
    }
    @GetMapping
    public ApiResponse<List<PatientResponse>> getAllPatients() {
        return ApiResponse.<List<PatientResponse>>builder()
                .data(patientService.getAllPatients()).build();
    }
}
