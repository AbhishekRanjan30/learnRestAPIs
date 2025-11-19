package com.coding.api.learnRestAPIs.controller;

import com.coding.api.learnRestAPIs.dto.AddEmployeeRequestDto;
import com.coding.api.learnRestAPIs.dto.EmployeeDto;
import com.coding.api.learnRestAPIs.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
   private EmployeeService employeeService;

    @GetMapping("")
    public List<EmployeeDto> getAllEmployee(){
        return employeeService.getAllEmployee();
    }

    @GetMapping("{id}")
    public EmployeeDto getEmployeeById(@PathVariable Long id){
        return employeeService.getEmployeeById(id);
    }

    @PostMapping("")
    public EmployeeDto createNewEmployee(@RequestBody AddEmployeeRequestDto addEmployeeRequestDto){
        return employeeService.createNewEmployee(addEmployeeRequestDto);
    }

    @PutMapping("{id}")
    public EmployeeDto updateEmployeeDetails(@PathVariable Long id, @RequestBody AddEmployeeRequestDto addEmployeeRequestDto){
        return employeeService.updateEmployeeDetails(id,addEmployeeRequestDto);
    }

    @PatchMapping("{id}")
    public EmployeeDto updatePartialEmployee(@PathVariable Long id, @RequestBody Map<String, Object> updates){
        return employeeService.updatePartialDetails(id,updates);
    }

    @DeleteMapping("{id}")
    public void removeEmployee(@PathVariable Long id){
        employeeService.removeEmployee(id);
    }
}
