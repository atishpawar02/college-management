package com.jpatutorialhw.collegeManagementSystem.controller;

import com.jpatutorialhw.collegeManagementSystem.dto.AdmissionRecordDto;
import com.jpatutorialhw.collegeManagementSystem.entity.AdmissionRecord;
import com.jpatutorialhw.collegeManagementSystem.service.AdmissionRecordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admissions")
public class AdmissionRecordController {

    private final AdmissionRecordService admissionRecordService;

    public AdmissionRecordController(AdmissionRecordService admissionRecordService){
        this.admissionRecordService = admissionRecordService;
    }

    @GetMapping
    public List<AdmissionRecordDto> getAllAdmissionRecords(){
        return admissionRecordService.getAllAdmissionRecords();
    }

    @GetMapping("/{recordId}")
    public AdmissionRecordDto getAdmissionRecordById(@PathVariable Long recordId){
        return admissionRecordService.getAdmissionRecordById(recordId);
    }

    @PostMapping("/student/{studentId}")
    public AdmissionRecord assignAdmissionRecord(@PathVariable Long studentId, @RequestBody AdmissionRecord admissionRecord){
        return admissionRecordService.assignAdmissionRecord(admissionRecord, studentId);
    }
}
