package com.schoolManagementSys.userService.dto;

import com.schoolManagementSys.userService.model.UserStatus;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonResponse {
    private Long id;

    private String firstName;
    private String secondName;
    private String lastName;
    private String preferredName;

    private LocalDate dateOfBirth;
    private String gender;

    private String email;
    private String username;
    private String phoneNumber;
    private String address;

    private UserStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
