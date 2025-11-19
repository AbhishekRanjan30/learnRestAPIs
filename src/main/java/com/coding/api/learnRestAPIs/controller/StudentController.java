package com.coding.api.learnRestAPIs.controller;

import com.coding.api.learnRestAPIs.dto.AddStudentRequestDto;
import com.coding.api.learnRestAPIs.dto.StudentDto;
import com.coding.api.learnRestAPIs.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("")
    public ResponseEntity<List<StudentDto>> getAllData(){
       // return ResponseEntity.status(HttpStatus.ok).body(studentService.getAllData());
        return ResponseEntity.ok(studentService.getAllStudents());
    }
    @GetMapping("{id}")
    public ResponseEntity<StudentDto> getDataById(@PathVariable Long id){
        return ResponseEntity.ok(studentService.getDataById(id));
    }

    @PostMapping("")
    public ResponseEntity<StudentDto> createNewStudent(@RequestBody AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDto));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> removeStudentById(@PathVariable Long id){
        return studentService.deleteStudentById(id);
    }

    @PutMapping("{id}")
    public ResponseEntity<StudentDto> updateStudentById(@PathVariable Long id, @RequestBody AddStudentRequestDto addStudentRequestDto){

        return ResponseEntity.status(HttpStatus.OK).body(studentService.updateStudent(id,addStudentRequestDto));
    }

    @PatchMapping("{id}")
    public ResponseEntity<StudentDto> updatePartialStudent(@PathVariable Long id, @RequestBody Map<String,Object> updates){
        return ResponseEntity.ok(studentService.updatePartialStudent(id,updates));
    }

}
