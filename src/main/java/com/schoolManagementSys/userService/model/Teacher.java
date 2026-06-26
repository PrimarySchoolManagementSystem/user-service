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
                @Index(columnList = "employeeNumber"),
                @Index(columnList = "personId")
        }
)
public class Teacher { //to cover positions like schoolHead, deputyHead or these should go to admin
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private Long personId;
    @Column(nullable = false, unique = true)
    private String employeeNumber;
    private LocalDate commencementDate;
    private String major;
    private Long enrollmentId; // to connect gradeClass(for class) coming from enrollmentService.
    // Each class has a teacher in primary schools

//    @Enumerated(EnumType.STRING)
//    private AvailabityStatus availabilityStatus;
    //Instead of availabiltyStatus can't it use UserStatus?
}
