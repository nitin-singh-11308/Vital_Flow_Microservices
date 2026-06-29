package com.VitalFlow.eurekaserviceYoga.dto.request;

import com.VitalFlow.eurekaserviceYoga.enums.ExperienceLevel;
import com.VitalFlow.eurekaserviceYoga.enums.Gender;
import com.VitalFlow.eurekaserviceYoga.enums.PreferredBatch;
import lombok.Data;

import java.time.LocalDate;

@Data
public class YogaCoachRequestDto {
    private String fullName;
    private String email;
    private Long phone;
    private String age;
    private Gender gender;
    private String emergencyContact;
    private ExperienceLevel experienceLevel;
    private PreferredBatch preferredBatch;
}
