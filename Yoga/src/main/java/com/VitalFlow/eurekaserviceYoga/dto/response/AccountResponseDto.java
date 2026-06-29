package com.VitalFlow.eurekaserviceYoga.dto.response;

import com.VitalFlow.eurekaserviceYoga.enums.AccountStatus;
import lombok.Data;

@Data
public class AccountResponseDto {
    private Long id;
    private Double amount;
    private Boolean isPaid;
    private AccountStatus status;
}
