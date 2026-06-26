package com.schoolManagementSys.userService.dto;

import com.schoolManagementSys.userService.model.UserStatus;
import lombok.*;

@Getter
@Setter@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PersonUpdate {
    private String firstName;
    private String secondName;
    private String lastName;
    private String preferredName;

    private String phoneNumber;
    private String address;
    private UserStatus status;
}
