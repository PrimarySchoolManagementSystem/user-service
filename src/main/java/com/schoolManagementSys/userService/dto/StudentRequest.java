package com.schoolManagementSys.userService.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentRequest {
    private Long personId;
//    private String studentNumber; // studentNumber to be automatically generated in enrollmentService so this should be enrollemntId
    private Long enrollmentId;
    private LocalDate admissionDate;
}
