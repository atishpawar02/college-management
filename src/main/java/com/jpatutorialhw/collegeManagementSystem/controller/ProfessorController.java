package com.jpatutorialhw.collegeManagementSystem.controller;

import com.jpatutorialhw.collegeManagementSystem.dto.ProfessorDto;
import com.jpatutorialhw.collegeManagementSystem.entity.Professor;
import com.jpatutorialhw.collegeManagementSystem.service.ProfessorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/professor")
@RequiredArgsConstructor
public class ProfessorController {

    private final ProfessorService professorService;

    @GetMapping
    public List<ProfessorDto> getAllProfessors(){
        return professorService.getAllProfessors();
    }

    @GetMapping("/{professorId}")
    public ProfessorDto getProfessorById(@PathVariable Long professorId){
        return professorService.getProfessorById(professorId);
    }

    @PostMapping
    public ProfessorDto createProfessor(@RequestBody Professor professor){
        return professorService.createProfessor(professor);
    }

    @PostMapping("/professorId/{professorId}/studentId/{studentId}")
    public ProfessorDto assignStudentToProfessor(@PathVariable Long professorId, @PathVariable Long studentId){
        return professorService.assignStudentToProfessor(professorId, studentId);
    }
}
