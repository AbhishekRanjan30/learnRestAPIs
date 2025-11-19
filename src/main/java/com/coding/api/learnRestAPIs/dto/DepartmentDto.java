package com.coding.api.learnRestAPIs.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class DepartmentDto {

    private Long id;

    private String departmentName;

    public DepartmentDto(Long id, String departmentName) {
        this.id = id;
        this.departmentName = departmentName;
    }
}
