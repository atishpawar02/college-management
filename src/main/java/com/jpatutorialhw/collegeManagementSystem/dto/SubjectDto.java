package com.jpatutorialhw.collegeManagementSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.context.annotation.Primary;

import java.security.PrivateKey;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubjectDto {

    private Long id;
    private String title;
}
