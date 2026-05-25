package com.claimsync.claim.entity;

import javax.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "claims")
@Data
public class Claim {
    @Id
    @GeneratedValue
    private UUID id;
    
    @Column(unique = true)
    private String claimNumber;     // CLM-2026-XXXXXX
    
    private UUID policyId;
    private UUID customerId;
    private UUID assignedAdjusterId;       // nullable
    
    @Enumerated(EnumType.STRING)
    private ClaimType type;
    
    @Enumerated(EnumType.STRING)
    private ClaimStatus status;
    
    @Enumerated(EnumType.STRING)
    private Severity severity;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    private BigDecimal claimedAmount;
    private BigDecimal approvedAmount;     // nullable until APPROVED
    private LocalDate incidentDate;
    private String incidentLocation;
    
    // AI-populated fields
    private Integer fraudRiskScore;        // 0-100
    
    @Column(columnDefinition = "TEXT")
    private String fraudReasoning;
    
    private String aiCategory;             // ai-classified
    private BigDecimal aiEstimatedPayout;
    
    @CreationTimestamp
    private Instant createdAt;
    
    @UpdateTimestamp
    private Instant updatedAt;
}
