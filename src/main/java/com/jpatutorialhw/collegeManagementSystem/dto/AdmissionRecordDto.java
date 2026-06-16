package com.jpatutorialhw.collegeManagementSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.SQLOutput;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdmissionRecordDto {

    private Long id;
    private Integer fees;
    private String name;
}
