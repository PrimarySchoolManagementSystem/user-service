package com.schoolManagementSys.userService.service;

import com.schoolManagementSys.userService.dto.AdminRequest;
import com.schoolManagementSys.userService.dto.AdminResponse;

import java.util.List;

public interface AdminService {
    AdminResponse createAdmin(AdminRequest request);

    AdminResponse getAdminById(Long id);

    AdminResponse getAdminByPersonId(Long personId);

    List<AdminResponse> getAllAdmins();
}
