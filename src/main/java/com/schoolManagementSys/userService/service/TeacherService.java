package com.schoolManagementSys.userService.service;

import com.schoolManagementSys.userService.dto.TeacherRequest;
import com.schoolManagementSys.userService.dto.TeacherResponse;

import java.util.List;

public interface TeacherService {
    TeacherResponse createTeacher(TeacherRequest request);

    TeacherResponse getTeacherById(Long id);

    TeacherResponse getTeacherByPersonId(Long personId);

    List<TeacherResponse> getAllTeachers();
}
