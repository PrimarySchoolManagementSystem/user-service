package com.schoolManagementSys.userService.service;

import com.schoolManagementSys.userService.dto.StudentRequest;
import com.schoolManagementSys.userService.dto.StudentResponse;

import java.util.List;

public interface StudentService {
    StudentResponse createStudent(StudentRequest request);

    StudentResponse getById(Long id);

    StudentResponse getByPersonId(Long personId);

    StudentResponse getStudentByEnrollmentId(Long enrollmentId);

    StudentResponse updateStudent(Long id, StudentRequest request);

    void deactivateStudent(Long id);

    List<StudentResponse> getStudentsForGuardian(Long guardianId);

}
