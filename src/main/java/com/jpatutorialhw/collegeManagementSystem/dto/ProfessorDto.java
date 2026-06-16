package com.jpatutorialhw.collegeManagementSystem.dto;

import com.jpatutorialhw.collegeManagementSystem.entity.Subject;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.LinkedList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProfessorDto {

    private Long id;
    private String title;
    private List<String> subjectNames;
    private List<String> studentNames;

}
