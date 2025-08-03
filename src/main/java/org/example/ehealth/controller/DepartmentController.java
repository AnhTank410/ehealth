package org.example.ehealth.controller;

import lombok.RequiredArgsConstructor;
import org.example.ehealth.dto.request.DepartmentDTO;
import org.example.ehealth.dto.response.ApiResponse;
import org.example.ehealth.entities.Department;
import org.example.ehealth.service.DepartmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;
    @PostMapping("/create")
    public ApiResponse<DepartmentDTO> create(@RequestBody DepartmentDTO dto) {
        return ApiResponse.<DepartmentDTO>builder()
                .data(departmentService.createDepartment(dto))
                .build();
    }
    @GetMapping
    public ApiResponse<List<DepartmentDTO>> getAll() {
        return ApiResponse.<List<DepartmentDTO>>builder()
                .data(departmentService.getAllDepartments())
                .build();
    }
    @GetMapping("/{id}")
    public ApiResponse<DepartmentDTO> getById(@PathVariable Long id) {
        return ApiResponse.<DepartmentDTO>builder()
                .data(departmentService.getDepartmentById(id))
                .build();
    }
    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(@PathVariable Long id) {
        departmentService.deteleDepartment(id);
        return ApiResponse.<String>builder().data("success").build();
    }
}
