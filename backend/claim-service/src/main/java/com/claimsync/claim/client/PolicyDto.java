package com.claimsync.claim.client;

import lombok.Data;
import java.math.BigDecimal;
import java.util.UUID;

@Data
public class PolicyDto {
    private UUID id;
    private UUID customerId;
    private BigDecimal coverageAmount;
    private String status;
}
