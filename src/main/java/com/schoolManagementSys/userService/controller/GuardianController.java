package com.schoolManagementSys.userService.controller;

import com.schoolManagementSys.userService.dto.GuardianRequest;
import com.schoolManagementSys.userService.dto.GuardianResponse;
import com.schoolManagementSys.userService.service.GuardianService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/parents")
public class GuardianController {
    @Autowired
    private GuardianService guardianService;

    @PostMapping
    public ResponseEntity<GuardianResponse> createGuardian(@RequestBody GuardianRequest request) {
        return ResponseEntity.ok(guardianService.createGuardian(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GuardianResponse> getGuardianById(@PathVariable Long id) {
        return ResponseEntity.ok(guardianService.getGuardianById(id));
    }

    @GetMapping("/person/{personId}")
    public ResponseEntity<GuardianResponse> getGuardianByPersonId(@PathVariable Long personId) {
        return ResponseEntity.ok(guardianService.getGuardianByPersonId(personId));
    }
}
