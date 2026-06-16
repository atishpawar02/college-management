package com.jpatutorialhw.collegeManagementSystem.controller;

import com.jpatutorialhw.collegeManagementSystem.dto.StudentDto;
import com.jpatutorialhw.collegeManagementSystem.entity.Student;
import com.jpatutorialhw.collegeManagementSystem.service.StudentService;
import lombok.Getter;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @GetMapping
    public List<StudentDto> getAllStudents(){
        return studentService.getAllStudents();
    }

    @GetMapping("/{studentId}")
    public StudentDto getStudentById(@PathVariable Long studentId){
        return studentService.getStudentById(studentId);
    }


    @PostMapping
    public StudentDto createStudent(@RequestBody Student student){
       return studentService.createStudent(student);
    }

    @PostMapping("/studentId/{studentId}/subjectId/{subjectId}")
    public StudentDto assignSubjectToStudent(@PathVariable Long studentId, @PathVariable Long subjectId){
        return studentService.assignSubjectToStudent(studentId, subjectId);
    }
}
