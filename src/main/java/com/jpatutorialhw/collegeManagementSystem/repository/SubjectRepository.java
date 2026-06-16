package com.jpatutorialhw.collegeManagementSystem.repository;

import com.jpatutorialhw.collegeManagementSystem.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
}