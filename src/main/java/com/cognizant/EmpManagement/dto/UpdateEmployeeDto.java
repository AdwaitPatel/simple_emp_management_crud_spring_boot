package com.cognizant.EmpManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateEmployeeDto {

    private String name;
    private String email;
    private Integer age;
    private Double salary;

}
