package com.coding.api.learnRestAPIs.service.impl;

import com.coding.api.learnRestAPIs.dto.AddEmployeeRequestDto;
import com.coding.api.learnRestAPIs.dto.EmployeeDto;
import com.coding.api.learnRestAPIs.dto.StudentDto;
import com.coding.api.learnRestAPIs.entity.Employee;
import com.coding.api.learnRestAPIs.repository.EmployeeRepository;
import com.coding.api.learnRestAPIs.repository.StudentRepository;
import com.coding.api.learnRestAPIs.service.EmployeeService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.List;
import java.util.Map;

@Service
public class EmployeeServiceimpl implements EmployeeService {

    @Autowired
   private EmployeeRepository employeeRepository;

    @Autowired
    private  ModelMapper modelMapper;


    @Override
    public List<EmployeeDto> getAllEmployee() {

        List<Employee> allEmployye = employeeRepository.findAll();
        //return modelMapper.map(allEmployye,EmployeeDto.class);
        //return allEmployye.stream().map( employee -> modelMapper.map(allEmployye, EmployeeDto.class)).toList();
        return allEmployye.stream().map(employee -> new EmployeeDto(employee.getId(),employee.getName(),employee.getSalary(),employee.getDepartment())).toList();
    }

    @Override
    public EmployeeDto getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id).orElseThrow( () -> new IllegalArgumentException("Employee is not found with the ID :- "+id));
        EmployeeDto employeeDto = modelMapper.map(employee, EmployeeDto.class);
        return  employeeDto;
    }

    @Override
    public EmployeeDto createNewEmployee(AddEmployeeRequestDto addEmployeeRequestDto) {
        Employee employee = modelMapper.map(addEmployeeRequestDto, Employee.class);
        Employee newEmployee = employeeRepository.save(employee);
        return modelMapper.map(newEmployee, EmployeeDto.class);
    }

    @Override
    public EmployeeDto updateEmployeeDetails(Long id, AddEmployeeRequestDto addEmployeeRequestDto) {
        Employee employee = employeeRepository.findById(id).orElseThrow( () -> new IllegalArgumentException("Employe is not found with the id :- " +id ));
        modelMapper.map(addEmployeeRequestDto, employee);
        Employee updateEmployee = employeeRepository.save(employee);
        return modelMapper.map(updateEmployee, EmployeeDto.class);
    }

    @Override
    public EmployeeDto updatePartialDetails(Long id, Map<String, Object> updates) {
        Employee employee = employeeRepository.findById(id).orElseThrow( () -> new IllegalArgumentException("Employee is not found with the Id :- " + id));
        updates.forEach((field,value ) -> {
            switch(field){
                case "name" : employee.setName((String)value);
                                break;
                case "department" : employee.setDepartment((String)value);
                                break;
                case "salary" : employee.setSalary((Long)value);
                                break;
                default : throw new IllegalArgumentException("No field found with the name :- " + field);
            }
        });

        Employee newEmployee = employeeRepository.save(employee);
        return modelMapper.map(newEmployee, EmployeeDto.class);
    }

    @Override
    public void removeEmployee(Long id) {
        Employee employee = employeeRepository.findById(id).orElseThrow( ()-> new IllegalArgumentException("Employee is not found with the id :- " +id));
        if (!employeeRepository.existsById(id)) {
            throw new IllegalArgumentException("Employee is not found with the id :- " + id);
        }
            employeeRepository.deleteById(id);
    }
}
