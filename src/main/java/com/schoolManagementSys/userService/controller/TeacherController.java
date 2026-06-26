package com.schoolManagementSys.userService.controller;

import com.schoolManagementSys.userService.dto.TeacherRequest;
import com.schoolManagementSys.userService.dto.TeacherResponse;
import com.schoolManagementSys.userService.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {
    @Autowired
    private TeacherService teacherService;

    @PostMapping
    public ResponseEntity<TeacherResponse> createTeacher(@RequestBody TeacherRequest request) {
        return ResponseEntity.ok(teacherService.createTeacher(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TeacherResponse> getTeacherById(@PathVariable Long id) {
        return ResponseEntity.ok(teacherService.getTeacherById(id));
    }

    @GetMapping("/person/{personId}")
    public ResponseEntity<TeacherResponse> getTeacherByPersonId(@PathVariable Long personId) {
        return ResponseEntity.ok(teacherService.getTeacherByPersonId(personId));
    }

    @GetMapping
    public ResponseEntity<List<TeacherResponse>> getAllTeachers() {
        return ResponseEntity.ok(teacherService.getAllTeachers());
    }
}
