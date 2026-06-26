package com.schoolManagementSys.userService.dto;

import lombok.*;

@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class GuardianRequest {
    private Long personId;
    private String occupation;
    private String relationship;
}
