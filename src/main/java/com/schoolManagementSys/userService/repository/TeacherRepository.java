package com.schoolManagementSys.userService.repository;

import com.schoolManagementSys.userService.model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
    Optional<Teacher> findByEmployeeNumber(String employeeNumber);
    Optional<Teacher> findByPersonId(Long personId);
}
