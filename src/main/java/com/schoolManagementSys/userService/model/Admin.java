package com.schoolManagementSys.userService.model;

import jakarta.persistence.*;
import lombok.*;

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
public class Admin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private Long personId;
    @Column(nullable = false, unique = true)
    private String employeeNumber;

    private String department;

    @Enumerated(EnumType.STRING)
    private AdminLevel adminLevel;
}
