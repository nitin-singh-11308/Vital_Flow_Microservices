package com.VitalFlow.eurekaserviceYoga.service;

import com.VitalFlow.eurekaserviceYoga.dto.request.YogaCoachRequestDto;
import com.VitalFlow.eurekaserviceYoga.dto.response.GenericResponseDto;
import com.VitalFlow.eurekaserviceYoga.dto.response.YogaCoachResponseDto;
import com.VitalFlow.eurekaserviceYoga.exception.YogaCoachNotFoundException;
import com.VitalFlow.eurekaserviceYoga.model.YogaCoach;
import com.VitalFlow.eurekaserviceYoga.repository.YogaCoachRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class YogaCoachServiceImpl implements YogaCoachService {
    @Autowired
    private YogaCoachRepository yogaCoachRepository;

    @Override
    public YogaCoachResponseDto registerYogaCoach(YogaCoachRequestDto yogaCoachRequestDto) {
        YogaCoach yogaCoach = new YogaCoach();

        yogaCoach = mapYogaCoachRequestDtoToYogaCoach(yogaCoach, yogaCoachRequestDto);

//        saving yogaCoach in repository
        yogaCoachRepository.save(yogaCoach);

        return mapYogaCoachToYogaCoachResponseDto(yogaCoach);
    }

    @Override
    public YogaCoachResponseDto getYogaCoach(UUID uuid) {
        YogaCoach yogaCoach = yogaCoachRepository.findById(uuid)
                .orElseThrow(() ->
                        new YogaCoachNotFoundException("Yoga coach " + uuid + " not found"));
        return mapYogaCoachToYogaCoachResponseDto(yogaCoach);
    }

    @Override
    public List<YogaCoachResponseDto> getAllYogaCoaches() {
        List<YogaCoach> yogaCoachList = yogaCoachRepository.findAll();

        List<YogaCoachResponseDto> yogaCoachResponseDtoList = new ArrayList<>();
        for (YogaCoach yogaCoach : yogaCoachList) {
            yogaCoachResponseDtoList.add(mapYogaCoachToYogaCoachResponseDto(yogaCoach));
        }
        return  yogaCoachResponseDtoList;
    }

    @Override
    public YogaCoachResponseDto updateYogaCoach(UUID uuid, YogaCoachRequestDto yogaCoachRequestDto) {
        YogaCoach yogaCoach = yogaCoachRepository.findById(uuid).orElseThrow( () ->
                new YogaCoachNotFoundException("Yoga coach " + uuid + " not found"));
        yogaCoach = mapYogaCoachRequestDtoToYogaCoach(yogaCoach, yogaCoachRequestDto);
        yogaCoachRepository.save(yogaCoach);

        return mapYogaCoachToYogaCoachResponseDto(yogaCoach);
    }

    @Override
    public GenericResponseDto removeYogaCoach(UUID uuid) {
        YogaCoach yogaCoach = yogaCoachRepository.findById(uuid) .orElseThrow( () ->
                new YogaCoachNotFoundException("Yoga coach " + uuid + " not found"));

        GenericResponseDto genericResponseDto = new GenericResponseDto();

        if (yogaCoach != null) {
            String name = yogaCoach.getFullName();
            yogaCoachRepository.deleteById(uuid);

            genericResponseDto.setSuccess(true);
            genericResponseDto.setMessage("Yoga coach with name " + name + " was deleted");

            return genericResponseDto;
        }
        else {
            genericResponseDto.setSuccess(false);
            genericResponseDto.setMessage("No Yoga coach found");
            return genericResponseDto;
        }
    }


    //Helper Method

//Map yogaCoach to yogaCoachResponseDto
    private YogaCoachResponseDto mapYogaCoachToYogaCoachResponseDto (YogaCoach yogaCoach) {
        YogaCoachResponseDto yogaCoachResponseDto = new YogaCoachResponseDto();
        yogaCoachResponseDto.setId(yogaCoach.getId());
        yogaCoachResponseDto.setFullName(yogaCoach.getFullName());
        yogaCoachResponseDto.setEmail(yogaCoach.getEmail());
        yogaCoachResponseDto.setPhone(yogaCoach.getPhone());
        yogaCoachResponseDto.setEmergencyContact(yogaCoach.getEmergencyContact());
        yogaCoachResponseDto.setAge(yogaCoach.getAge());
        yogaCoachResponseDto.setGender(yogaCoach.getGender());
        yogaCoachResponseDto.setExperienceLevel(yogaCoach.getExperienceLevel());
        yogaCoachResponseDto.setPreferredBatch(yogaCoach.getPreferredBatch());

        return yogaCoachResponseDto;
    }

//    Map yogaCoachResponseDto to yogaCoach
    private YogaCoach mapYogaCoachRequestDtoToYogaCoach(YogaCoach yogaCoach, YogaCoachRequestDto yogaCoachRequestDto) {
        yogaCoach.setFullName(yogaCoachRequestDto.getFullName());
        yogaCoach.setEmail(yogaCoachRequestDto.getEmail());
        yogaCoach.setPhone(yogaCoachRequestDto.getPhone());
        yogaCoach.setEmergencyContact(yogaCoachRequestDto.getEmergencyContact());
        yogaCoach.setAge(yogaCoachRequestDto.getAge());
        yogaCoach.setGender(yogaCoachRequestDto.getGender());
        yogaCoach.setExperienceLevel(yogaCoachRequestDto.getExperienceLevel());
        yogaCoach.setPreferredBatch(yogaCoachRequestDto.getPreferredBatch());

        return yogaCoach;


    }
}

