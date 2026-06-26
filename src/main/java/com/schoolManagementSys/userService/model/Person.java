package com.schoolManagementSys.userService.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(
        indexes = {
                @Index(columnList = "email"),
                @Index(columnList = "username")
        }
)
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String firstName;

    private String secondName;

    @Column(nullable = false)
    private String lastName;

    private String preferredName;

    private LocalDate dateOfBirth;
    private String gender;

    @Column(unique = true)
    private String nationalId;// add regex for this

    @Column(unique = true, nullable = false)
    @Email(message = "Please provide a valid email address")
    private String email; // make sure its a valid email

    private String username; // can be optional giving the user option to signin using email and guardians
    // should always login using studentNumber to access their kid's information.
    // the reason I used identifier in authService

    @Pattern(regexp = "^\\+?[0-9]{9,15}$")
    private String phoneNumber; // regex or making sure it's a valid phone number
    private String address;

    @Enumerated(EnumType.STRING)
    private UserStatus status;

    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
