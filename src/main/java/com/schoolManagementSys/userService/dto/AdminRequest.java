package com.schoolManagementSys.userService.dto;

import com.schoolManagementSys.userService.model.AdminLevel;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor@Builder
@Getter@Setter
public class AdminRequest {
    private Long personId;
    private String department;
    private AdminLevel adminLevel;
}
