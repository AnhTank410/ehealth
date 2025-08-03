package org.example.ehealth.controller;

import lombok.RequiredArgsConstructor;
import org.example.ehealth.dto.request.AppoimentRequest;
import org.example.ehealth.dto.response.ApiResponse;
import org.example.ehealth.dto.response.AppointmentResponse;
import org.example.ehealth.service.AppointmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping
    public ApiResponse<AppointmentResponse> createAppointment(@RequestBody AppoimentRequest request) {
        AppointmentResponse created = appointmentService.createAppointment(request);
        return ApiResponse.<AppointmentResponse>builder()
                        .message("Appointment created successfully")
                        .data(created)
                        .build();

    }

    @PutMapping("/{id}")
    public ApiResponse<AppointmentResponse> updateAppointment(@PathVariable Long id,@RequestBody AppoimentRequest request) {
        AppointmentResponse updated = appointmentService.updateAppointment(id,request);
        return ApiResponse.<AppointmentResponse>builder()
                        .message("Appointment updated successfully")
                        .data(updated)
                        .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<AppointmentResponse> getAppointment(@PathVariable long id) {
        AppointmentResponse result = appointmentService.getAppointment(id);
        return
                ApiResponse.<AppointmentResponse>builder()
                        .message("Appointment fetched successfully")
                        .data(result)
                        .build();
    }

    @GetMapping
    public ApiResponse<List<AppointmentResponse>> getAllAppointments() {
        List<AppointmentResponse> result = appointmentService.getAppointments();
        return ApiResponse.<List<AppointmentResponse>>builder()
                        .message("Appointments list fetched successfully")
                        .data(result)
                        .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteAppointment(@PathVariable long id) {
        appointmentService.deleteAppointment(id);
        return ApiResponse.<Void>builder()
                        .message("Appointment deleted successfully")
                        .build();
    }
    @GetMapping("/doctor/{id}")
    public ApiResponse<List<AppointmentResponse>> getAppointmentsByDoctor(@PathVariable long id) {
        List<AppointmentResponse> result = appointmentService.getAppointmentByDoctorId(id);
        return ApiResponse.<List<AppointmentResponse>>builder()
                .message("Appointments list fetched successfully")
                .data(result).build();
    }
    @GetMapping("/patient/{id}")
    public ApiResponse<List<AppointmentResponse>> getAppointmentsByPatient(@PathVariable long id) {
        List<AppointmentResponse> result = appointmentService.getAppointmentByPatientId(id);
        return ApiResponse.<List<AppointmentResponse>>builder()
                .message("Appointments list fetched successfully")
                .data(result).build();
    }
}
