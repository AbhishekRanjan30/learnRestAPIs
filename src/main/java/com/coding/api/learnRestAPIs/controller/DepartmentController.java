package com.coding.api.learnRestAPIs.controller;

import com.coding.api.learnRestAPIs.dto.AddDepartmentDto;
import com.coding.api.learnRestAPIs.dto.DepartmentDto;
import com.coding.api.learnRestAPIs.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    DepartmentService departmentService;

    @PostMapping("")
    public DepartmentDto createDepartment(@RequestBody AddDepartmentDto addDepartmentDto){
        return departmentService.createDepartment(addDepartmentDto);
    }

    @GetMapping("{id}")
    public DepartmentDto getDepartmentById(@PathVariable Long id){
        return departmentService.getDepartmentById(id);
    }

    @GetMapping("")
    public List<DepartmentDto> getAllDepartment(){
        return departmentService.getAllDepartment();
    }

    @PutMapping("{id}")
    public DepartmentDto updateDepartmentDetails(@PathVariable Long id, @RequestBody AddDepartmentDto addDepartmentDto){
        return departmentService.updateDepartmentDetails(id,addDepartmentDto);
    }

    @PatchMapping("{id}")
    public DepartmentDto updatepartialDetails(@PathVariable Long id, @RequestBody Map<String, Object> updates){
        return departmentService.updatePartialDetails(id, updates);
    }

    @DeleteMapping("{id}")
    public void removeDepartment(@PathVariable Long id){
        departmentService.removeDepartmentById(id);
    }

}
