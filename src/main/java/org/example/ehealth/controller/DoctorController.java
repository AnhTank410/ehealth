package org.example.ehealth.controller;

import lombok.RequiredArgsConstructor;
import org.example.ehealth.dto.request.DoctorRequest;
import org.example.ehealth.dto.response.ApiResponse;
import org.example.ehealth.dto.response.DoctorResponse;
import org.example.ehealth.entities.Doctor;
import org.example.ehealth.service.DoctorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctor")
@RequiredArgsConstructor
public class DoctorController {
    private final DoctorService doctorService;
    @GetMapping("/{id}")
    public ApiResponse<DoctorResponse> getDoctor(@PathVariable Long id) {
        return ApiResponse.<DoctorResponse>builder()
                .data(doctorService.getDoctor(id)).build();
    }
    @PostMapping("/create")
    public ApiResponse<DoctorResponse> createDoctor(@RequestBody DoctorRequest doctorRequest) {
        return ApiResponse.<DoctorResponse>builder()
                .data(doctorService.createDoctor(doctorRequest)).build();
    }
    @PutMapping("/update")
    public ApiResponse<DoctorResponse> updateDoctor(@PathVariable Long id,@RequestBody DoctorRequest doctorRequest) {
        return ApiResponse.<DoctorResponse>builder()
                .data(doctorService.updateDoctor(id,doctorRequest)).build();
    }
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return ApiResponse.<String>builder().data("success").build();
    }
    @GetMapping
    public ApiResponse<List<DoctorResponse>> getAllDoctors() {
        return ApiResponse.<List<DoctorResponse>>builder().data(doctorService.getAllDoctors()).build();
    }
}
