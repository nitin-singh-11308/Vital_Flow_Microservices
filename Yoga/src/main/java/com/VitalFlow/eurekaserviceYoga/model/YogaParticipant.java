package com.VitalFlow.eurekaserviceYoga.model;

import com.VitalFlow.eurekaserviceYoga.enums.Gender;
import com.VitalFlow.eurekaserviceYoga.enums.PreferredBatch;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "yogaParticipant")
public class YogaParticipant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String email;
    private Long phoneNumber;
    private Long emergencyContactNumber;
    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Enumerated(EnumType.STRING)
    private PreferredBatch preferredBatch;
}
