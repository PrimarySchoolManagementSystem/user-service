package com.schoolManagementSys.userService.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonRequest {
    private String firstName;
    private String secondName;
    private String lastName;
    private String preferredName;

    private LocalDate dateOfBirth;
    private String gender;

    private String nationalId;
    private String email;
    private String username;
    private String phoneNumber;
    private String address;
}
