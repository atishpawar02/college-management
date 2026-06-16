package com.jpatutorialhw.collegeManagementSystem.config;

import com.jpatutorialhw.collegeManagementSystem.dto.AdmissionRecordDto;
import com.jpatutorialhw.collegeManagementSystem.dto.ProfessorDto;
import com.jpatutorialhw.collegeManagementSystem.entity.AdmissionRecord;
import com.jpatutorialhw.collegeManagementSystem.entity.Professor;
import com.jpatutorialhw.collegeManagementSystem.entity.Student;
import com.jpatutorialhw.collegeManagementSystem.entity.Subject;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.stream.Collectors;

@Configuration
public class ModelConfig {


    @Bean
    public ModelMapper getModelMapper(){
        ModelMapper modelMapper = new ModelMapper();

        modelMapper.typeMap(AdmissionRecord.class, AdmissionRecordDto.class)
                .addMapping(src-> src.getStudent().getName(), AdmissionRecordDto::setName);

        modelMapper.typeMap(Professor.class, ProfessorDto.class)
                .addMapping(professor ->professor.getSubjects() == null ? null:
                                professor.getSubjects()
                        .stream()
                        .map(Subject::getTitle)
                        .collect(Collectors.toList()),
                        ProfessorDto::setSubjectNames)
                .addMapping(student->student.getStudents() == null ? null:
                                student.getStudents()
                        .stream()
                        .map(Student::getName)
                        .collect(Collectors.toList()),
                        ProfessorDto::setStudentNames);
        return modelMapper;

    }

}
