package com.schoolManagementSys.userService.controller;

import com.schoolManagementSys.userService.dto.AdminRequest;
import com.schoolManagementSys.userService.dto.AdminResponse;
import com.schoolManagementSys.userService.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admins")
public class AdminController {
    @Autowired
    private AdminService adminService;

    @PostMapping
    public ResponseEntity<AdminResponse> createAdmin(@RequestBody AdminRequest request) {
        return ResponseEntity.ok(adminService.createAdmin(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdminResponse> getAdminById(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.getAdminById(id));
    }

    @GetMapping("/person/{personId}")
    public ResponseEntity<AdminResponse> getAdminByPersonId(@PathVariable Long personId) {
        return ResponseEntity.ok(adminService.getAdminByPersonId(personId));
    }

    @GetMapping
    public ResponseEntity<List<AdminResponse>> getAllAdmins() {
        return ResponseEntity.ok(adminService.getAllAdmins());
    }
}
