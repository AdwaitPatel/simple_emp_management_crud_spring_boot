package com.cognizant.EmpManagement.service;

import com.cognizant.EmpManagement.dto.CreateEmployeeDto;
import com.cognizant.EmpManagement.dto.EmployeeResponseDto;
import com.cognizant.EmpManagement.dto.UpdateEmployeeDto;
import com.cognizant.EmpManagement.entity.Employee;
import com.cognizant.EmpManagement.mapper.EmployeeMapper;
import com.cognizant.EmpManagement.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    @Autowired
    public EmployeeServiceImpl(
            EmployeeRepository employeeRepository,
            EmployeeMapper employeeMapper
    ) {
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
    }

    @Override
    public EmployeeResponseDto createEmployee(CreateEmployeeDto dto) {

        Employee employee = employeeMapper.toEntity(dto);
        Employee savedEmp = employeeRepository.save(employee);
        return employeeMapper.toResponseDto(savedEmp);

    }

    @Override
    public EmployeeResponseDto getEmployeeById(Long id) {
       Employee emp = employeeRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("ID not found"));

       return employeeMapper.toResponseDto(emp);
    }

    @Override
    public List<EmployeeResponseDto> getAllEmployees() {
        List<Employee> emp = employeeRepository.findAll();
        List<EmployeeResponseDto> employees = new ArrayList<>();

        for (Employee e : emp) {
            employees.add(employeeMapper.toResponseDto(e));
        }

        return employees;
    }

    @Override
    public EmployeeResponseDto updateEmployee(Long id, UpdateEmployeeDto employee) {

        Employee existingEmployee = employeeRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("ID not found"));

        employeeMapper.updateEntity(employee, existingEmployee);

        Employee emp = employeeRepository.save(existingEmployee);

        return employeeMapper.toResponseDto(emp);
    }

    @Override
    public Boolean deleteEmployee(Long id) {
        Employee existingEmployee = employeeRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("ID not found"));

        employeeRepository.deleteById(id);
        return true;
    }
}
