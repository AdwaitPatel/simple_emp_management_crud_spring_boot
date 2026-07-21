package com.cognizant.EmpManagement.entity;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "employee")
@Schema(description = "Student Entity")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Employee ID", example = "1")
    private Long id;

    @Schema(description = "Employee Name", example = "David Jim")
    private String name;

    @Schema(description = "Email Address", example = "david12@gmail.com")
    private String email;

    @Schema(description = "Employee Age", example = "23")
    private Integer age;

    @Schema(description = "Employee Monthly Salary", example = "35000")
    private Double salary;
}
