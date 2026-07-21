package com.cognizant.EmpManagement.service;

import com.cognizant.EmpManagement.dto.CreateEmployeeDto;
import com.cognizant.EmpManagement.dto.EmployeeResponseDto;
import com.cognizant.EmpManagement.dto.UpdateEmployeeDto;
import com.cognizant.EmpManagement.entity.Employee;
import com.cognizant.EmpManagement.exception.BadRequestException;
import com.cognizant.EmpManagement.exception.DuplicateResourceException;
import com.cognizant.EmpManagement.exception.ResourceNotFoundException;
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

        if(employeeRepository.existsByEmail(dto.getEmail())){
            throw new DuplicateResourceException("Email already exists");
        }

        if(dto.getSalary() < 0){
            throw new BadRequestException("Salary cannot be negative");
        }

        Employee employee = employeeMapper.toEntity(dto);
        Employee savedEmp = employeeRepository.save(employee);
        return employeeMapper.toResponseDto(savedEmp);

    }

    @Override
    public EmployeeResponseDto getEmployeeById(Long id) {
       Employee emp = employeeRepository
               .findById(id)
               .orElseThrow(() ->
                       new ResourceNotFoundException(
                               "Employee with id " + id + " doesn't exist"));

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

        if(employee.getSalary() < 0){
            throw new BadRequestException("Salary cannot be negative");
        }

        Employee existingEmployee = employeeRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee with id " + id + " doesn't exist"));

        employeeMapper.updateEntity(employee, existingEmployee);

        Employee emp = employeeRepository.save(existingEmployee);

        return employeeMapper.toResponseDto(emp);
    }

    @Override
    public Boolean deleteEmployee(Long id) {
        Employee existingEmployee = employeeRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee with id " + id + " doesn't exist"));

        employeeRepository.deleteById(id);
        return true;
    }
}
