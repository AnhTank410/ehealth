package org.example.ehealth.controller;

import lombok.RequiredArgsConstructor;
import org.example.ehealth.dto.request.MedicalRecordRequest;
import org.example.ehealth.dto.response.ApiResponse;
import org.example.ehealth.dto.response.MedicalRecordResponse;
import org.example.ehealth.service.MedicalRecordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicalRecord")
@RequiredArgsConstructor
public class MedicalRecordController {
    private final MedicalRecordService medicalRecordService;
    @GetMapping("/{id}")
    public ApiResponse<MedicalRecordResponse> getMedicalRecord(@PathVariable Long id) {
        return ApiResponse.<MedicalRecordResponse>builder()
                .data(medicalRecordService.getMedicalRecordById(id)).build();
    }
    @GetMapping("patient/{id}")
    public ApiResponse<List<MedicalRecordResponse>> getPatientMedicalRecord(@PathVariable Long id) {
        return ApiResponse.<List<MedicalRecordResponse>>builder()
                .data(medicalRecordService.getMedicalRecordsByPatient(id))
                .build();
    }
    @PostMapping
    public ApiResponse<MedicalRecordResponse> createMedicalRecord(@RequestBody MedicalRecordRequest request) {
        return ApiResponse.<MedicalRecordResponse>builder()
                .data(medicalRecordService.createMedicalRecord(request)).build();
    }
    @PutMapping("/{id}")
    public ApiResponse<MedicalRecordResponse> updateMedicalRecord(@PathVariable Long id,@RequestBody MedicalRecordRequest request) {
        return ApiResponse.<MedicalRecordResponse>builder()
                .data(medicalRecordService.updateMedicalRecord(id,request)).build();
    }
    @DeleteMapping("{id}")
    public ApiResponse<MedicalRecordResponse> deleteMedicalRecord(@PathVariable Long id) {
        medicalRecordService.deleteMedicalRecord(id);
        return ApiResponse.<MedicalRecordResponse>builder()
                .message("success").build();
    }
}
