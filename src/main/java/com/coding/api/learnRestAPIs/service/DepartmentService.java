package com.coding.api.learnRestAPIs.service;

import com.coding.api.learnRestAPIs.dto.AddDepartmentDto;
import com.coding.api.learnRestAPIs.dto.DepartmentDto;

import java.util.List;
import java.util.Map;

public interface DepartmentService {

    DepartmentDto createDepartment(AddDepartmentDto addDepartmentDto);

    DepartmentDto getDepartmentById(Long id);

    List<DepartmentDto> getAllDepartment();

    DepartmentDto updateDepartmentDetails(Long id, AddDepartmentDto addDepartmentDto);

    DepartmentDto updatePartialDetails(Long id, Map<String, Object> updates);

    void removeDepartmentById(Long id);
}
