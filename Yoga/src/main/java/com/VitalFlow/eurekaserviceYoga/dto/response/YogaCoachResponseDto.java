package com.VitalFlow.eurekaserviceYoga.dto.response;

import com.VitalFlow.eurekaserviceYoga.enums.ExperienceLevel;
import com.VitalFlow.eurekaserviceYoga.enums.Gender;
import com.VitalFlow.eurekaserviceYoga.enums.PreferredBatch;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class YogaCoachResponseDto {

    @Id
    private UUID id;

    private String fullName;
    private String email;
    private Long phone;
    private String emergencyContact;
    private String age;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Enumerated(EnumType.STRING)
    private ExperienceLevel experienceLevel;

    @Enumerated(EnumType.STRING)
    private PreferredBatch preferredBatch;
}
