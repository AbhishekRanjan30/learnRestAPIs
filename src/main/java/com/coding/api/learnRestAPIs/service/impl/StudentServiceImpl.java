package com.coding.api.learnRestAPIs.service.impl;

import com.coding.api.learnRestAPIs.dto.AddStudentRequestDto;
import com.coding.api.learnRestAPIs.dto.StudentDto;
import com.coding.api.learnRestAPIs.entity.Student;
import com.coding.api.learnRestAPIs.repository.StudentRepository;
import com.coding.api.learnRestAPIs.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.Banner;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;

import java.util.List;
import java.util.Map;


@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private  StudentRepository studentRepository;
    @Autowired
    private  ModelMapper modelMapper;


    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();

//        List<StudentDto> studentDto = students
//                .stream()
//                .map( student -> new
//                        StudentDto(student.getId(),student.getName(),student.getEmail()))
//                .toList();
//        return studentDto;

        return students.stream()
                .map(student -> new StudentDto(student.getId(),student.getName(),student.getEmail())).toList();
    }

    @Override
    public StudentDto getDataById(Long id) {
        Student students = studentRepository.findById(id).orElseThrow( () -> new IllegalArgumentException("Student not found with the ID " + id));
        StudentDto studentDto= modelMapper.map(students,StudentDto.class);
        return studentDto;
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        Student newStudent = modelMapper.map(addStudentRequestDto, Student.class);
        Student student = studentRepository.save(newStudent);
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public ResponseEntity<Void> deleteStudentById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student not found with the Id "+id);
        }
            studentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto) {
        Student students = studentRepository.findById(id).orElseThrow( () -> new  IllegalArgumentException("Student not found with Id :- " + id));
        modelMapper.map(addStudentRequestDto, students);

        students = studentRepository.save(students);
        return modelMapper.map(students, StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudent(Long id, Map<String, Object> updates) {
        Student students = studentRepository.findById(id).orElseThrow( () -> new  IllegalArgumentException("Student not found with Id :- " + id));
        updates.forEach((field,value) ->{
            switch (field){
                case "name" : students.setName((String) value);
                break;
                case "email" : students.setEmail((String) value);
                break;
                default:
                    throw new IllegalArgumentException("Field is not supported");
            }
        });
        Student savedStudents = studentRepository.save(students);
        return modelMapper.map(savedStudents, StudentDto.class);
    }
}
