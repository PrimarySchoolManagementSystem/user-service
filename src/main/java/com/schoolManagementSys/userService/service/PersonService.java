package com.schoolManagementSys.userService.service;

import com.schoolManagementSys.userService.dto.PersonRequest;
import com.schoolManagementSys.userService.dto.PersonResponse;
import com.schoolManagementSys.userService.dto.PersonUpdate;

public interface PersonService {
    PersonResponse createPerson(PersonRequest request);

    PersonResponse getPersonById(Long id);

    PersonResponse getPersonByEmail(String email);

    PersonResponse getPersonByUsername(String username);

    PersonResponse updatePerson(Long id, PersonUpdate request);
}
