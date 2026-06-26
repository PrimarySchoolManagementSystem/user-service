package com.schoolManagementSys.userService.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeacherRequest {
    private Long personId;
    private String major;
    private LocalDate commencementDate;
    private Long enrollmentId; // for gradeClass
}
