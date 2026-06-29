package com.VitalFlow.eurekaserviceYoga.controller;

import com.VitalFlow.eurekaserviceYoga.dto.request.YogaCoachRequestDto;
import com.VitalFlow.eurekaserviceYoga.dto.response.GenericResponseDto;
import com.VitalFlow.eurekaserviceYoga.dto.response.YogaCoachResponseDto;
import com.VitalFlow.eurekaserviceYoga.service.YogaCoachService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/yoga-coach")
public class YogaCoachController {
    @Autowired
    private YogaCoachService yogaCoachService;

    @PostMapping
    public ResponseEntity<YogaCoachResponseDto> registerYogaCoach(@RequestBody YogaCoachRequestDto yogaCoachRequestDto) {
        return new ResponseEntity<>(yogaCoachService.registerYogaCoach(yogaCoachRequestDto), HttpStatus.valueOf(200));
    }

    @GetMapping("/{id}")
    public ResponseEntity<YogaCoachResponseDto> getYogaCoach(@PathVariable("id") UUID uuid) {
        return new ResponseEntity<>(yogaCoachService.getYogaCoach(uuid), HttpStatus.valueOf(200));
    }

    @GetMapping
    public ResponseEntity<List<YogaCoachResponseDto>> getAllYogaCoach() {
        return new ResponseEntity<>(yogaCoachService.getAllYogaCoaches(), HttpStatus.valueOf(200));
    }

    @PutMapping("/{uuid}")
    public ResponseEntity<YogaCoachResponseDto> updateYogaCoach(@PathVariable UUID uuid, @RequestBody YogaCoachRequestDto yogaCoachRequestDto) {
        return new ResponseEntity<>(yogaCoachService.updateYogaCoach(uuid, yogaCoachRequestDto), HttpStatus.valueOf(200));
    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<GenericResponseDto> deleteYogaCoach(@PathVariable UUID uuid) {
        return new ResponseEntity<>(yogaCoachService.removeYogaCoach(uuid), HttpStatus.valueOf(200));
    }
}
