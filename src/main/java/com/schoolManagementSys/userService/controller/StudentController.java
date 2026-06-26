package com.schoolManagementSys.userService.controller;

import com.schoolManagementSys.userService.dto.StudentRequest;
import com.schoolManagementSys.userService.dto.StudentResponse;
import com.schoolManagementSys.userService.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<StudentResponse> createStudent(
            @RequestBody StudentRequest request) {
        return ResponseEntity.ok(studentService.createStudent(request));
    }

    @GetMapping("/enrollment/{enrollmentId}")
    public ResponseEntity<StudentResponse> getByEnrollmentId(
            @PathVariable Long enrollmentId) {
        return ResponseEntity.ok(studentService.getStudentByEnrollmentId(enrollmentId));
    }

    @GetMapping("/guardian/{guardianId}")
    public ResponseEntity<List<StudentResponse>> getStudentsForGuardian(
            @PathVariable Long guardianId) {
        return ResponseEntity.ok(studentService.getStudentsForGuardian(guardianId));
    }

    @PutMapping("/{id}/deactivate")
    public ResponseEntity<Void> deactivateStudent(@PathVariable Long id) {
        studentService.deactivateStudent(id);
        return ResponseEntity.noContent().build();
    }
}
