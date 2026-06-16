package com.jpatutorialhw.collegeManagementSystem.service;

import com.jpatutorialhw.collegeManagementSystem.dto.AdmissionRecordDto;
import com.jpatutorialhw.collegeManagementSystem.entity.AdmissionRecord;
import com.jpatutorialhw.collegeManagementSystem.entity.Student;
import com.jpatutorialhw.collegeManagementSystem.repository.AdmissionRecordRepository;
import com.jpatutorialhw.collegeManagementSystem.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdmissionRecordService {

    private final AdmissionRecordRepository admissionRecordRepository;
    private final ModelMapper modelMapper;
    private final StudentRepository studentRepository;


    public List<AdmissionRecordDto> getAllAdmissionRecords() {

        List<AdmissionRecord> records = admissionRecordRepository.findAll();
        return records.stream()
                .map(admissionRecord-> modelMapper.map(admissionRecord, AdmissionRecordDto.class))
                .collect(Collectors.toList());
    }

    public AdmissionRecordDto getAdmissionRecordById(Long recordId){

        AdmissionRecord record = admissionRecordRepository.findById(recordId).orElseThrow();
        return modelMapper.map(record, AdmissionRecordDto.class);
    }

    public AdmissionRecord assignAdmissionRecord(AdmissionRecord admissionRecord, Long studentId){

        Student student = studentRepository.findById(studentId).orElseThrow();
        admissionRecord.setStudent(student);
        return admissionRecordRepository.save(admissionRecord);
    }


}
