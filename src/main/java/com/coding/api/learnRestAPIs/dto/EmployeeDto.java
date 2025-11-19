package com.coding.api.learnRestAPIs.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EmployeeDto {
    private Long id;
    private String name;
    private String department;
    private Long salary;

    public EmployeeDto(Long id, String name, Long salary, String department) {
        this.id = id;
        this.salary = salary;
        this.department = department;
        this.name = name;
    }
}
