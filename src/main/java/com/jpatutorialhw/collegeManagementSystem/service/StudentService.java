package com.jpatutorialhw.collegeManagementSystem.service;

import com.jpatutorialhw.collegeManagementSystem.dto.StudentDto;
import com.jpatutorialhw.collegeManagementSystem.entity.Student;
import com.jpatutorialhw.collegeManagementSystem.entity.Subject;
import com.jpatutorialhw.collegeManagementSystem.repository.StudentRepository;
import com.jpatutorialhw.collegeManagementSystem.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;
    private final SubjectRepository subjectRepository;

    public List<StudentDto> getAllStudents(){

        List<Student> students = studentRepository.findAll();
        return students.stream()
                .map(student -> modelMapper.map(student, StudentDto.class))
                .collect(Collectors.toList());
    }

    public StudentDto getStudentById(Long studentId){

        Student student = studentRepository.findById(studentId).orElseThrow();
        return modelMapper.map(student, StudentDto.class);
    }

    public StudentDto createStudent(Student student){
        Student student1 = studentRepository.save(student);
        return modelMapper.map(student1, StudentDto.class);
    }

    public StudentDto assignSubjectToStudent(Long studentId, Long subjectId){

        Student student = studentRepository.findById(studentId).orElseThrow();
        Subject subject = subjectRepository.findById(subjectId).orElseThrow();

        student.getSubjects().add(subject);
        Student student1 = studentRepository.save(student);

        return modelMapper.map(student1, StudentDto.class);
    }
}
