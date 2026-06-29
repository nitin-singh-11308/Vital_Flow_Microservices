package com.VitalFlow.eurekaserviceYoga.service;

import com.VitalFlow.eurekaserviceYoga.dto.request.YogaCoachRequestDto;
import com.VitalFlow.eurekaserviceYoga.dto.response.GenericResponseDto;
import com.VitalFlow.eurekaserviceYoga.dto.response.YogaCoachResponseDto;

import java.util.List;
import java.util.UUID;

public interface YogaCoachService {
    YogaCoachResponseDto registerYogaCoach(YogaCoachRequestDto  yogaCoachRequestDto);
    YogaCoachResponseDto getYogaCoach(UUID id);
    List<YogaCoachResponseDto> getAllYogaCoaches();
    YogaCoachResponseDto updateYogaCoach(UUID uuid, YogaCoachRequestDto yogaCoachRequestDto);
    GenericResponseDto removeYogaCoach(UUID uuid);
}
