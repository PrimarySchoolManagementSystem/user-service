package com.schoolManagementSys.userService.service.serviceImpl;

import com.schoolManagementSys.userService.dto.PersonRequest;
import com.schoolManagementSys.userService.dto.PersonResponse;
import com.schoolManagementSys.userService.dto.PersonUpdate;
import com.schoolManagementSys.userService.model.Person;
import com.schoolManagementSys.userService.model.UserStatus;
import com.schoolManagementSys.userService.repository.PersonRepository;
import com.schoolManagementSys.userService.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PersonServiceImpl implements PersonService {
    @Autowired
    private PersonRepository personRepository;

    @Override
    public PersonResponse createPerson(PersonRequest request) {

        // Email uniqueness
        personRepository.findByEmail(request.getEmail())
                .ifPresent(p -> {
                    throw new IllegalStateException("Email already exists");
                });

        Person person = Person.builder()
                .firstName(request.getFirstName())
                .secondName(request.getSecondName())
                .lastName(request.getLastName())
                .preferredName(request.getPreferredName())
                .dateOfBirth(request.getDateOfBirth())
                .gender(request.getGender())
                .nationalId(request.getNationalId())
                .email(request.getEmail())
                .username(request.getUsername())
                .phoneNumber(request.getPhoneNumber())
                .address(request.getAddress())
                .status(UserStatus.ACTIVE)
                .build();

        Person saved = personRepository.save(person);
        return mapToResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public PersonResponse getPersonById(Long id) {
        Person person = personRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Person not found"));
        return mapToResponse(person);
    }

    @Override
    @Transactional(readOnly = true)
    public PersonResponse getPersonByEmail(String email) {
        Person person = personRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Person not found"));
        return mapToResponse(person);
    }

    @Override
    @Transactional(readOnly = true)
    public PersonResponse getPersonByUsername(String username) {
        Person person = personRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Person not found"));
        return mapToResponse(person);
    }

    @Override
    public PersonResponse updatePerson(Long id, PersonUpdate request) {

        Person person = personRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Person not found"));

        if (request.getFirstName() != null) person.setFirstName(request.getFirstName());
        if (request.getSecondName() != null) person.setSecondName(request.getSecondName());
        if (request.getLastName() != null) person.setLastName(request.getLastName());
        if (request.getPreferredName() != null) person.setPreferredName(request.getPreferredName());
        if (request.getPhoneNumber() != null) person.setPhoneNumber(request.getPhoneNumber());
        if (request.getAddress() != null) person.setAddress(request.getAddress());
        if (request.getStatus() != null) person.setStatus(request.getStatus());

        return mapToResponse(personRepository.save(person));
    }

    // ---------- Mapper ----------
    private PersonResponse mapToResponse(Person person) {
        return PersonResponse.builder()
                .id(person.getId())
                .firstName(person.getFirstName())
                .secondName(person.getSecondName())
                .lastName(person.getLastName())
                .preferredName(person.getPreferredName())
                .dateOfBirth(person.getDateOfBirth())
                .gender(person.getGender())
                .email(person.getEmail())
                .username(person.getUsername())
                .phoneNumber(person.getPhoneNumber())
                .address(person.getAddress())
                .status(person.getStatus())
                .createdAt(person.getCreatedAt())
                .updatedAt(person.getUpdatedAt())
                .build();
    }
}
