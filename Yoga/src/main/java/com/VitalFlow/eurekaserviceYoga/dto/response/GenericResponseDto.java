package com.VitalFlow.eurekaserviceYoga.dto.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GenericResponseDto {
    private boolean success;
    private String message;
    private Object details;
}
