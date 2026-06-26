package com.schoolManagementSys.userService.dto;

import com.schoolManagementSys.userService.model.AdminLevel;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminResponse {
    private Long id;
    private Long personId;

    private String employeeNumber;
    private String department;
    private AdminLevel adminLevel;
}
