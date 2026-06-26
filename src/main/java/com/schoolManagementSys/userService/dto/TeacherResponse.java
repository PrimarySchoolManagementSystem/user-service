package com.schoolManagementSys.userService.dto;

import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@Builder
@NoArgsConstructor
@Getter
@Setter
public class TeacherResponse {
    private Long id;
    private Long personId;

    private String employeeNumber;
    private String major;
    private LocalDate commencementDate;
    private Long enrollmentId;
}
