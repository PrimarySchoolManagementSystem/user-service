package com.schoolManagementSys.userService.service.serviceImpl;

import com.schoolManagementSys.userService.dto.AdminRequest;
import com.schoolManagementSys.userService.dto.AdminResponse;
import com.schoolManagementSys.userService.model.Admin;
import com.schoolManagementSys.userService.model.Person;
import com.schoolManagementSys.userService.repository.AdminRepository;
import com.schoolManagementSys.userService.repository.PersonRepository;
import com.schoolManagementSys.userService.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class AdminServiceImpl implements AdminService {
    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PersonRepository personRepository;

    @Override
    public AdminResponse createAdmin(AdminRequest request) {

        // 1️⃣ Validate Person
        Person person = personRepository.findById(request.getPersonId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Person not found with id: " + request.getPersonId()));

        // 2️⃣ Enforce uniqueness
        adminRepository.findByPersonId(request.getPersonId())
                .ifPresent(a -> {
                    throw new IllegalStateException("Admin already exists for this person");
                });

        // 3️⃣ Create Admin
        Admin admin = Admin.builder()
                .personId(request.getPersonId())
                .employeeNumber(generateEmployeeNumber())
                .department(request.getDepartment())
                .adminLevel(request.getAdminLevel())
                .build();

        Admin saved = adminRepository.save(admin);

        // 4️⃣ Map to response
        return mapToResponse(saved);
    }

    @Override
    public AdminResponse getAdminById(Long id) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Admin not found"));
        return mapToResponse(admin);
    }

    @Override
    public AdminResponse getAdminByPersonId(Long personId) {
        Admin admin = adminRepository.findByPersonId(personId)
                .orElseThrow(() -> new IllegalArgumentException("Admin not found"));
        return mapToResponse(admin);
    }

    @Override
    public List<AdminResponse> getAllAdmins() {
        return adminRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // 🔹 Helper methods

    private AdminResponse mapToResponse(Admin admin) {
        return AdminResponse.builder()
                .id(admin.getId())
                .personId(admin.getPersonId())
                .employeeNumber(admin.getEmployeeNumber())
                .department(admin.getDepartment())
                .adminLevel(admin.getAdminLevel())
                .build();
    }

    private String generateEmployeeNumber() {
        return "ADM-" + System.currentTimeMillis();
    }
}
