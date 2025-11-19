package com.coding.api.learnRestAPIs.dto;

import lombok.Data;

@Data
public class AddEmployeeRequestDto {
    private String name;
    private String department;
    private Long salary;
}
