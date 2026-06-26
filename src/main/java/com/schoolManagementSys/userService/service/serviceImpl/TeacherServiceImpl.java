package com.schoolManagementSys.userService.service.serviceImpl;

import com.schoolManagementSys.userService.dto.TeacherRequest;
import com.schoolManagementSys.userService.dto.TeacherResponse;
import com.schoolManagementSys.userService.model.Person;
import com.schoolManagementSys.userService.model.Teacher;
import com.schoolManagementSys.userService.repository.PersonRepository;
import com.schoolManagementSys.userService.repository.TeacherRepository;
import com.schoolManagementSys.userService.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class TeacherServiceImpl implements TeacherService {
    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private PersonRepository personRepository;

    @Override
    public TeacherResponse createTeacher(TeacherRequest request) {

        // 1️⃣ Validate Person
        Person person = personRepository.findById(request.getPersonId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Person not found with id: " + request.getPersonId()));

        // 2️⃣ Ensure uniqueness
        teacherRepository.findByPersonId(request.getPersonId())
                .ifPresent(t -> {
                    throw new IllegalStateException("Teacher already exists for this person");
                });

        // 3️⃣ Create Teacher
        Teacher teacher = Teacher.builder()
                .personId(request.getPersonId())
                .employeeNumber(generateEmployeeNumber())
                .major(request.getMajor())
                .commencementDate(request.getCommencementDate())
                .enrollmentId(request.getEnrollmentId())
                .build();

        Teacher saved = teacherRepository.save(teacher);

        // 4️⃣ Map to response
        return mapToResponse(saved);
    }

    @Override
    public TeacherResponse getTeacherById(Long id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Teacher not found"));
        return mapToResponse(teacher);
    }

    @Override
    public TeacherResponse getTeacherByPersonId(Long personId) {
        Teacher teacher = teacherRepository.findByPersonId(personId)
                .orElseThrow(() -> new IllegalArgumentException("Teacher not found"));
        return mapToResponse(teacher);
    }

    @Override
    public List<TeacherResponse> getAllTeachers() {
        return teacherRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // 🔹 Helper methods

    private TeacherResponse mapToResponse(Teacher teacher) {
        return TeacherResponse.builder()
                .id(teacher.getId())
                .personId(teacher.getPersonId())
                .employeeNumber(teacher.getEmployeeNumber())
                .major(teacher.getMajor())
                .commencementDate(teacher.getCommencementDate())
                .enrollmentId(teacher.getEnrollmentId())
                .build();
    }

    private String generateEmployeeNumber() {
        return "EMP-" + System.currentTimeMillis();
    }
}
