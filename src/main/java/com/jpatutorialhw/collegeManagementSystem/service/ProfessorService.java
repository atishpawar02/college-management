package com.jpatutorialhw.collegeManagementSystem.service;

import com.jpatutorialhw.collegeManagementSystem.dto.ProfessorDto;
import com.jpatutorialhw.collegeManagementSystem.entity.Professor;
import com.jpatutorialhw.collegeManagementSystem.entity.Student;
import com.jpatutorialhw.collegeManagementSystem.repository.ProfessorRepository;
import com.jpatutorialhw.collegeManagementSystem.repository.StudentRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProfessorService {

    private final ProfessorRepository professorRepository;
    private final ModelMapper modelMapper;
    private final StudentRepository studentRepository;

    public List<ProfessorDto> getAllProfessors(){

        List<Professor> professors = professorRepository.findAll();
        return professors.stream()
                .map(professor -> modelMapper.map(professor, ProfessorDto.class))
                .collect(Collectors.toList());
    }

    public ProfessorDto getProfessorById(Long professorId){

        Professor professor = professorRepository.findById(professorId).orElseThrow();
        return modelMapper.map(professor, ProfessorDto.class);
    }

    public ProfessorDto createProfessor(Professor professor){
        Professor professorDetails = professorRepository.save(professor);
        return modelMapper.map(professorDetails, ProfessorDto.class);
    }

    public ProfessorDto assignStudentToProfessor(Long professorId, Long studentId){
        Professor professor = professorRepository.findById(professorId).orElseThrow();
        Student student = studentRepository.findById(studentId).orElseThrow();

        professor.getStudents().add(student);
        Professor professor1 = professorRepository.save(professor);
        return modelMapper.map(professor1, ProfessorDto.class);

    }
}
