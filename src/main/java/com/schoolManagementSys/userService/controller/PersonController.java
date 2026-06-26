package com.schoolManagementSys.userService.controller;

import com.schoolManagementSys.userService.dto.PersonRequest;
import com.schoolManagementSys.userService.dto.PersonResponse;
import com.schoolManagementSys.userService.dto.PersonUpdate;
import com.schoolManagementSys.userService.service.PersonService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/persons")
public class PersonController {
    @Autowired
    private PersonService personService;

    @PostMapping
    public ResponseEntity<PersonResponse> createPerson(@Valid @RequestBody PersonRequest request) {
        PersonResponse response = personService.createPerson(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonResponse> getPersonById(@PathVariable Long id) {
        return ResponseEntity.ok(personService.getPersonById(id));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<PersonResponse> getPersonByEmail(@PathVariable String email) {
        return ResponseEntity.ok(personService.getPersonByEmail(email));
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<PersonResponse> getPersonByUsername(@PathVariable String username) {
        return ResponseEntity.ok(personService.getPersonByUsername(username));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PersonResponse> updatePerson(@PathVariable Long id,
                                                       @Valid @RequestBody PersonUpdate request) {
        return ResponseEntity.ok(personService.updatePerson(id, request));
    }
}
