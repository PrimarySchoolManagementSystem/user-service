package com.schoolManagementSys.userService.dto;

import lombok.*;

import java.util.Set;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuardianResponse {
    private Long id;
    private Long personId;

    private String occupation;
    private String relationship;

    // Explicit, no JPA magic
    private Set<Long> studentIds;
}
