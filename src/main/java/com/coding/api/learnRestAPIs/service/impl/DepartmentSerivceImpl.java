package com.coding.api.learnRestAPIs.service.impl;

import com.coding.api.learnRestAPIs.dto.AddDepartmentDto;
import com.coding.api.learnRestAPIs.dto.DepartmentDto;
import com.coding.api.learnRestAPIs.entity.Department;
import com.coding.api.learnRestAPIs.repository.DepartmentRepository;
import com.coding.api.learnRestAPIs.service.DepartmentService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class DepartmentSerivceImpl implements DepartmentService {

    @Autowired
    ModelMapper modelMapper;
    @Autowired
    DepartmentRepository departmentRepository;


    @Override
    public DepartmentDto createDepartment(AddDepartmentDto addDepartmentDto) {
        Department newDepartment = modelMapper.map(addDepartmentDto, Department.class);
        Department department = departmentRepository.save(newDepartment);

        return modelMapper.map(department, DepartmentDto.class);
    }

    @Override
    public DepartmentDto getDepartmentById(Long id) {
        Department department = departmentRepository.findById(id).orElseThrow( () -> new IllegalArgumentException("Department not found with the id :- " + id));
        return modelMapper.map(department,DepartmentDto.class);
    }

    @Override
    public List<DepartmentDto> getAllDepartment() {
        List<Department> department = departmentRepository.findAll();
        return department.stream().map( department1 -> new DepartmentDto(department1.getId(),department1.getDepartmentName())).toList();
    }

    @Override
    public DepartmentDto updateDepartmentDetails(Long id, AddDepartmentDto addDepartmentDto) {
        Department department = departmentRepository.findById(id).orElseThrow( () -> new IllegalArgumentException("Department not found with the Id :- " + id));
        modelMapper.map(addDepartmentDto,department);
        Department updateDepartment = departmentRepository.save(department);
        return modelMapper.map(updateDepartment , DepartmentDto.class);
    }

    @Override
    public DepartmentDto updatePartialDetails(Long id, Map<String, Object> updates) {
        Department department = departmentRepository.findById(id).orElseThrow( () -> new IllegalArgumentException("Department is not found with the id : - " + id));
        updates.forEach((field, value) -> {
            switch(field){
                case "departmentName" : department.setDepartmentName((String)value);
                                        break;
                default: throw new IllegalArgumentException(" Invalid field value");
            }
        });
        Department updateDepartment = departmentRepository.save(department);
        return modelMapper.map(updateDepartment, DepartmentDto.class);
    }

    @Override
    public void removeDepartmentById(Long id) {
        if(!departmentRepository.existsById(id)){
            throw  new IllegalArgumentException("Depatment is not found with the Id :- " + id);
        }
        departmentRepository.deleteById(id);
    }
}
