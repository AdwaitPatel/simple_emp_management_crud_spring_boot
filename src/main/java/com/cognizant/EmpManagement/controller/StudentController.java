package com.cognizant.EmpManagement.controller;

import com.cognizant.EmpManagement.dto.CreateEmployeeDto;
import com.cognizant.EmpManagement.dto.EmployeeResponseDto;
import com.cognizant.EmpManagement.dto.UpdateEmployeeDto;
import com.cognizant.EmpManagement.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
@Tag(name = "Employee Management")
public class StudentController {

    private final EmployeeService service;

    @Autowired
    public StudentController(EmployeeService service) {
        this.service = service;
    }

    // create emp
    @Operation(summary = "Create an Employee")
    @PostMapping("")
    public ResponseEntity<EmployeeResponseDto> createEmployee(
            @Valid @RequestBody CreateEmployeeDto employeeReqBody) {

        EmployeeResponseDto createdEmp = service.createEmployee(employeeReqBody);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdEmp);
    }

    // get an employee
    @Operation(summary = "Get an Employee By Id")
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDto> getEmployeeByID(@PathVariable("id") Long id) {

        EmployeeResponseDto empRes = service.getEmployeeById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(empRes);
    }

    // get all employees
    @Operation(summary = "Get All Employees")
    @GetMapping("")
    public ResponseEntity<List<EmployeeResponseDto>> getAllEmployees() {
        List<EmployeeResponseDto> employees = service.getAllEmployees();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(employees);
    }

    // update an employee
    @Operation(summary = "Update an Employee By Id")
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDto> updateEmployee(
            @PathVariable("id") Long id,
            @Valid @RequestBody UpdateEmployeeDto employeeReqBody
    ) {
        EmployeeResponseDto updatedEmp = service.updateEmployee(id, employeeReqBody);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(updatedEmp);
    }

    // delete an employee
    @Operation(summary = "Delete an Employee By Id")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
        Boolean isDeleted = service.deleteEmployee(id);

        if (!isDeleted) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Employee not deleted");
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Employee is deleted successfully");
    }

}
