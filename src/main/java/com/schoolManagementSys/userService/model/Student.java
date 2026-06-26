package com.schoolManagementSys.userService.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(
        indexes = {
                @Index(columnList = "enrollmentId"),
                @Index(columnList = "personId"),
        }
)
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private Long personId;

    //    private String studentNumber; // Add generate studentNumber in enrollmentService, thus this shouldn't be here

    @Column(nullable = false, unique = true)
  private Long enrollmentId; // for studentNumber
    private LocalDate admissionDate;
    @Enumerated(EnumType.STRING)
    private StudentStatus studentStatus;

//    consider adding class and grade from enrollment here
}
