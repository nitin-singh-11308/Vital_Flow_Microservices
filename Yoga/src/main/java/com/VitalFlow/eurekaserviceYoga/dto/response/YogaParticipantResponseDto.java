package com.VitalFlow.eurekaserviceYoga.dto.response;

import com.VitalFlow.eurekaserviceYoga.enums.Gender;
import com.VitalFlow.eurekaserviceYoga.enums.PreferredBatch;
import lombok.Data;

import java.time.LocalDate;

@Data
public class YogaParticipantResponseDto {
    private Long id;
    private String fullName;
    private String email;
    private Long phone;
    private Long emergencyContact;
    private LocalDate dateOfBirth;
    private Gender gender;
    private PreferredBatch preferredBatch;
}
