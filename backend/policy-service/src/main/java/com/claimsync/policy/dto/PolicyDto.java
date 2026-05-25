package com.claimsync.policy.dto;

import com.claimsync.policy.entity.PolicyStatus;
import com.claimsync.policy.entity.PolicyType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data
public class PolicyDto {
    private UUID id;
    private String policyNumber;
    private UUID customerId;
    private UUID agentId;
    private PolicyType type;
    private BigDecimal coverageAmount;
    private BigDecimal premium;
    private BigDecimal deductible;
    private LocalDate startDate;
    private LocalDate endDate;
    private PolicyStatus status;
    private String coverageDetails;
}
