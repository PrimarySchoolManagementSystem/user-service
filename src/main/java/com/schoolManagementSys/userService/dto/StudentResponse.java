package com.schoolManagementSys.userService.dto;

import com.schoolManagementSys.userService.model.StudentStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentResponse {
    private Long id;
    private Long personId;

//    private String studentNumber; //coming from enrollmentService
    private Long enrollmentId;
    private LocalDate admissionDate;
    private StudentStatus studentStatus;
}
