package com.schoolManagementSys.userService.service.serviceImpl;

import com.schoolManagementSys.userService.dto.GuardianRequest;
import com.schoolManagementSys.userService.dto.GuardianResponse;
import com.schoolManagementSys.userService.model.Student;
import com.schoolManagementSys.userService.model.Guardian;
import com.schoolManagementSys.userService.repository.GuardianRepository;
import com.schoolManagementSys.userService.repository.PersonRepository;
import com.schoolManagementSys.userService.repository.StudentRepository;
import com.schoolManagementSys.userService.service.GuardianService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class GuardianServiceImpl implements GuardianService {
    @Autowired
    private GuardianRepository guardianRepository;

    @Autowired
    private PersonRepository personRepository;

    @Override
    public GuardianResponse createGuardian(GuardianRequest request) {

        personRepository.findById(request.getPersonId())
                .orElseThrow(() -> new IllegalArgumentException("Person not found"));

        Guardian guardian = Guardian.builder()
                .personId(request.getPersonId())
                .occupation(request.getOccupation())
                .relationship(request.getRelationship())
                .build();

        return mapToResponse(guardianRepository.save(guardian));
    }

    @Override
    public GuardianResponse getGuardianById(Long id) {
        Guardian guardian = guardianRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Guardian not found"));
        return mapToResponse(guardian);
    }

    @Override
    public GuardianResponse getGuardianByPersonId(Long personId) {
        Guardian guardian = guardianRepository.findByPersonId(personId)
                .orElseThrow(() -> new IllegalArgumentException("Guardian not found"));
        return mapToResponse(guardian);
    }

    @Override
    public Set<Long> getStudentIdsForGuardian(Long guardianId) {
        Guardian guardian = guardianRepository.findById(guardianId)
                .orElseThrow(() -> new IllegalArgumentException("Guardian not found"));

        return guardian.getStudents()
                .stream()
                .map(Student::getId)
                .collect(Collectors.toSet());
    }

    private GuardianResponse mapToResponse(Guardian guardian) {
        return GuardianResponse.builder()
                .id(guardian.getId())
                .personId(guardian.getPersonId())
                .occupation(guardian.getOccupation())
                .relationship(guardian.getRelationship())
                .studentIds(
                        guardian.getStudents()
                                .stream()
                                .map(Student::getId)
                                .collect(Collectors.toSet())
                )
                .build();
    }
}
