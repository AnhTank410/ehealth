package org.example.ehealth.service;

import org.example.ehealth.dto.request.DepartmentDTO;
import org.example.ehealth.entities.Department;
import org.example.ehealth.exception.AppException;
import org.example.ehealth.exception.ErrorCode;
import org.example.ehealth.reponsitory.DepartmentReponsitory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
public class DepartmentService {
    @Autowired
    private DepartmentReponsitory reponsitory;

    public DepartmentDTO createDepartment(DepartmentDTO departmentDTO) {
        Department department = new Department();
        department.setName(departmentDTO.getName());
        reponsitory.save(department);
        return departmentDTO;
    }
    public List<DepartmentDTO> getAllDepartments() {
        return reponsitory.findAll().stream().map(
            dept -> {
                DepartmentDTO departmentDTO=new DepartmentDTO();
                departmentDTO.setName(dept.getName());
                return departmentDTO;
            }
        ).collect(Collectors.toList());
    }
    public DepartmentDTO getDepartmentById(Long id) {
        Department department = reponsitory.findById(id).orElseThrow(
                ()-> new AppException(ErrorCode.USER_NOT_FOUND)
        );
        DepartmentDTO departmentDTO=new DepartmentDTO();
        departmentDTO.setName(department.getName());
        return departmentDTO;
    }
    public void deteleDepartment(Long id) {
        if (reponsitory.existsById(id)) {
            reponsitory.deleteById(id);
        }else {
            throw new AppException(ErrorCode.NOT_FOUND);
        }

    }
}
