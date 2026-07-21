package com.cognizant.EmpManagement.service;


import com.cognizant.EmpManagement.dto.CreateEmployeeDto;
import com.cognizant.EmpManagement.dto.EmployeeResponseDto;
import com.cognizant.EmpManagement.dto.UpdateEmployeeDto;
import com.cognizant.EmpManagement.entity.Employee;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface EmployeeService {

    EmployeeResponseDto createEmployee(CreateEmployeeDto employee);
    EmployeeResponseDto getEmployeeById(Long id);
    List<EmployeeResponseDto> getAllEmployees();
    EmployeeResponseDto updateEmployee(Long id, UpdateEmployeeDto employee);
    Boolean deleteEmployee(Long id);

}
