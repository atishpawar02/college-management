package com.jpatutorialhw.collegeManagementSystem.service;

import com.jpatutorialhw.collegeManagementSystem.dto.SubjectDto;
import com.jpatutorialhw.collegeManagementSystem.entity.Professor;
import com.jpatutorialhw.collegeManagementSystem.entity.Subject;
import com.jpatutorialhw.collegeManagementSystem.repository.ProfessorRepository;
import com.jpatutorialhw.collegeManagementSystem.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SubjectService {

    private final SubjectRepository subjectRepository;
    private final ProfessorRepository professorRepository;
    private final ModelMapper modelMapper;

    public List<SubjectDto> getAllSubjects(){

        List<Subject> subjects = subjectRepository.findAll();
        return subjects.stream()
                .map(subject -> modelMapper.map(subject, SubjectDto.class))
                .collect(Collectors.toList());
    }

    public SubjectDto getSubjectById(Long subjectId){
        Subject subject = subjectRepository.findById(subjectId).orElseThrow();
        return modelMapper.map(subject, SubjectDto.class);
    }

    public SubjectDto createSubject(Subject subject){
       Subject subject1 = subjectRepository.save(subject);
       return modelMapper.map(subject1, SubjectDto.class);
    }

    public SubjectDto assignSubjectToProfessor(Long professorId, Subject subject){
        Professor professor = professorRepository.findById(professorId).orElseThrow();

        subject.setProfessor(professor);
        Subject subject2 = subjectRepository.save(subject);
        return modelMapper.map(subject2, SubjectDto.class);
    }
}
