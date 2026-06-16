package com.jpatutorialhw.collegeManagementSystem.repository;

import com.jpatutorialhw.collegeManagementSystem.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}