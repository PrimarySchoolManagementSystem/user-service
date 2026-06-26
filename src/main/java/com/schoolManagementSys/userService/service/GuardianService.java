package com.schoolManagementSys.userService.service;

import com.schoolManagementSys.userService.dto.GuardianRequest;
import com.schoolManagementSys.userService.dto.GuardianResponse;

import java.util.Set;

public interface GuardianService {
    GuardianResponse createGuardian(GuardianRequest request);

    GuardianResponse getGuardianById(Long id);

    GuardianResponse getGuardianByPersonId(Long personId);

    Set<Long> getStudentIdsForGuardian(Long guardianId);
}
