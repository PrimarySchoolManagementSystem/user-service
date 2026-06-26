package com.schoolManagementSys.userService.repository;

import com.schoolManagementSys.userService.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, Long> {
    Optional<Admin> findByEmployeeNumber(String employeeNumber);
    Optional<Admin> findByPersonId(Long personId);
}
