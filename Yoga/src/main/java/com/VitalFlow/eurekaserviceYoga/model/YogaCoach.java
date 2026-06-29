package com.VitalFlow.eurekaserviceYoga.model;

import com.VitalFlow.eurekaserviceYoga.enums.ExperienceLevel;
import com.VitalFlow.eurekaserviceYoga.enums.Gender;
import com.VitalFlow.eurekaserviceYoga.enums.PreferredBatch;
import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Data
@Entity
@Table(name = "yogaCoach")
public class YogaCoach {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String fullName;
    private String email;
    private Long phone;
    private String age;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private String emergencyContact;

    @Enumerated(EnumType.STRING)
    private ExperienceLevel experienceLevel;

    @Enumerated(EnumType.STRING)
    private PreferredBatch preferredBatch;




}
