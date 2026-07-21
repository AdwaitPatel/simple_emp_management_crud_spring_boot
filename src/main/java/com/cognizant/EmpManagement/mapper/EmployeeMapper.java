package com.cognizant.EmpManagement.mapper;

import com.cognizant.EmpManagement.dto.CreateEmployeeDto;
import com.cognizant.EmpManagement.dto.EmployeeResponseDto;
import com.cognizant.EmpManagement.dto.UpdateEmployeeDto;
import com.cognizant.EmpManagement.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    // CreateEmployeeDto -> Employee
    public Employee toEntity(CreateEmployeeDto dto) {

        Employee employee = new Employee();

        employee.setName(dto.getName());
        employee.setAge(dto.getAge());
        employee.setEmail(dto.getEmail());
        employee.setSalary(dto.getSalary());

        return employee;
    }

    // update the existing entity
    public void updateEntity(UpdateEmployeeDto dto, Employee employee) {

        employee.setName(dto.getName());
        employee.setAge(dto.getAge());
        employee.setEmail(dto.getEmail());
        employee.setSalary(dto.getSalary());

    }

    // Employee -> EmployeeResponseDto
    public EmployeeResponseDto toResponseDto(Employee employee) {

        EmployeeResponseDto dto = new EmployeeResponseDto();

        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setEmail(employee.getEmail());
        dto.setAge(employee.getAge());
        dto.setSalary(employee.getSalary());

        return dto;
    }


}
