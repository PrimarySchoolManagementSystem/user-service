package com.schoolManagementSys.userService.repository;

import com.schoolManagementSys.userService.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEnrollmentId(Long enrollmentId);
    Optional<Student> findByPersonId(Long personId);

    List<Student> findByIdIn(Set<Long> ids);
}
