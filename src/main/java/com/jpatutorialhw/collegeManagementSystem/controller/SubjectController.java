package com.jpatutorialhw.collegeManagementSystem.controller;

import com.jpatutorialhw.collegeManagementSystem.dto.SubjectDto;
import com.jpatutorialhw.collegeManagementSystem.entity.Subject;
import com.jpatutorialhw.collegeManagementSystem.service.SubjectService;
import jakarta.persistence.Lob;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subject")
@RequiredArgsConstructor
public class SubjectController {

    private final SubjectService subjectService;

    @GetMapping
    public List<SubjectDto> getAllSubjects(){
        return subjectService.getAllSubjects();
    }

    @GetMapping("/{subjectId}")
    public SubjectDto getSubjectById(@PathVariable Long subjectId){
        return subjectService.getSubjectById(subjectId);
    }

    @PostMapping
    public SubjectDto createSubject(@RequestBody Subject subject){
        return subjectService.createSubject(subject);
    }

    @PostMapping("professorId/{professorId}/subject")
    public SubjectDto assignSubjectToProfessor(@PathVariable Long professorId, @RequestBody Subject subject){
        return subjectService.assignSubjectToProfessor(professorId, subject);
    }
}
