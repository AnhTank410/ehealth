package org.example.ehealth.controller;

import lombok.RequiredArgsConstructor;
import org.example.ehealth.dto.request.EmployessRequest;
import org.example.ehealth.dto.response.ApiResponse;
import org.example.ehealth.dto.response.EmployessResponse;
import org.example.ehealth.service.EmployessService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employess")
@RequiredArgsConstructor
public class EmployessController {
    private final EmployessService employessService;
    @PostMapping
    public ApiResponse<EmployessResponse> createEmploy(@RequestBody EmployessRequest request) {
        return ApiResponse.<EmployessResponse>builder()
                .data(employessService.employessMap(employessService.createEmployess(request))).build();
    }
    @PutMapping("/{id}")
    public ApiResponse<EmployessResponse> updateEmployess(@PathVariable Long id, @RequestBody EmployessRequest request) {
        return ApiResponse.<EmployessResponse>builder()
                .data(employessService.employessMap(employessService.updateEmployess(id,request))).build();
    }
    @GetMapping("/users/{id}")
    public ApiResponse<EmployessResponse> getEmployessbyUsers(@PathVariable Long id) {
        return ApiResponse.<EmployessResponse>builder()
                .data(employessService.getEmployess(id)).build();
    }
    @GetMapping("/{id}")
    public ApiResponse<EmployessResponse> getEmloyessbyId(@PathVariable Long id) {
        return ApiResponse.<EmployessResponse>builder()
                .data(employessService.getEmployessByEmployessId(id)).build();
    }
    @GetMapping
    public ApiResponse<List<EmployessResponse>> getAllEmployess() {
        return ApiResponse.<List<EmployessResponse>>builder()
                .data(employessService.getAllEmployess()).build();
    }
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteEmployess(@PathVariable Long id) {
        employessService.deleteEmployess(id);
        return ApiResponse.<String>builder()
                .data("success").build();
    }
}
