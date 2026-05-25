package com.claimsync.claim.dto;

import com.claimsync.claim.entity.ClaimStatus;
import com.claimsync.claim.entity.ClaimType;
import com.claimsync.claim.entity.Severity;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data
public class ClaimDto {
    private UUID id;
    private String claimNumber;
    private UUID policyId;
    private UUID customerId;
    private UUID assignedAdjusterId;
    private ClaimType type;
    private ClaimStatus status;
    private Severity severity;
    private String description;
    private BigDecimal claimedAmount;
    private BigDecimal approvedAmount;
    private LocalDate incidentDate;
    private String incidentLocation;
    private Integer fraudRiskScore;
    private String fraudReasoning;
    private String aiCategory;
    private BigDecimal aiEstimatedPayout;
}
