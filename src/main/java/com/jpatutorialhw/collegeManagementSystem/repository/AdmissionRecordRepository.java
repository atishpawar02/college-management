package com.jpatutorialhw.collegeManagementSystem.repository;

import com.jpatutorialhw.collegeManagementSystem.entity.AdmissionRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdmissionRecordRepository extends JpaRepository<AdmissionRecord, Long> {
}