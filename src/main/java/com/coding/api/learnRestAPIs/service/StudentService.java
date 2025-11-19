package com.coding.api.learnRestAPIs.service;

import com.coding.api.learnRestAPIs.dto.AddStudentRequestDto;
import com.coding.api.learnRestAPIs.dto.StudentDto;
import org.springframework.http.ResponseEntity;

import java.net.URI;
import java.util.*;

public interface StudentService {

    public List<StudentDto> getAllStudents();
    public StudentDto getDataById(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    ResponseEntity<Void> deleteStudentById(Long id);

    StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePartialStudent(Long id, Map<String,Object> updates);
}
