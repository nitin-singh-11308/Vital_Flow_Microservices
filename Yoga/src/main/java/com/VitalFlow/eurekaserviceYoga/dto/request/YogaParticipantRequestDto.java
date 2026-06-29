package com.VitalFlow.eurekaserviceYoga.dto.request;

import lombok.Data;

import java.time.LocalDate;

@Data
public class YogaParticipantRequestDto {
    private String fullName;
    private String email;
    private Long phone;
    private LocalDate dateOfBirth;
    private String gender;
    private String emergencyContact;
    private String preferredBatch;
}
