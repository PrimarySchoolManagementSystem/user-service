package com.schoolManagementSys.userService.repository;

import com.schoolManagementSys.userService.model.Guardian;
import com.schoolManagementSys.userService.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GuardianRepository extends JpaRepository<Guardian, Long> {
    Optional<Guardian> findByPersonId(Long personId);
//    List<Student> findByGuardianId(Long Id);

}
