package com.jpatutorialhw.collegeManagementSystem.repository;

import com.jpatutorialhw.collegeManagementSystem.entity.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {
}