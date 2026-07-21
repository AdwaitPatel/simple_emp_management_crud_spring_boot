package com.cognizant.EmpManagement.repository;

import com.cognizant.EmpManagement.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    public Employee findByEmailAndName(String email, String name);
    public Boolean existsByEmail(String email);

}



