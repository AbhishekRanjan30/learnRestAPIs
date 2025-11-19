package com.coding.api.learnRestAPIs.service;

import com.coding.api.learnRestAPIs.dto.AddEmployeeRequestDto;
import com.coding.api.learnRestAPIs.dto.EmployeeDto;
import com.coding.api.learnRestAPIs.entity.Employee;

import java.util.List;
import java.util.Map;

public interface EmployeeService {

    public List<EmployeeDto> getAllEmployee();

    EmployeeDto getEmployeeById(Long id);

    EmployeeDto createNewEmployee(AddEmployeeRequestDto addEmployeeRequestDto);

    EmployeeDto updateEmployeeDetails(Long id, AddEmployeeRequestDto addEmployeeRequestDto);

    EmployeeDto updatePartialDetails(Long id, Map<String, Object> updates);

    void removeEmployee(Long id);
}
