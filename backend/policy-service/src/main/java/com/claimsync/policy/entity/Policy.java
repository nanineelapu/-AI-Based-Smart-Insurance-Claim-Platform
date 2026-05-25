package com.claimsync.policy.entity;

import javax.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "policies")
@Data
public class Policy {
    @Id
    @GeneratedValue
    private UUID id;
    
    @Column(unique = true)
    private String policyNumber;   // POL-2026-XXXXXX
    
    private UUID customerId;
    private UUID agentId;
    
    @Enumerated(EnumType.STRING)
    private PolicyType type;
    
    private BigDecimal coverageAmount;
    private BigDecimal premium;
    private BigDecimal deductible;
    private LocalDate startDate;
    private LocalDate endDate;
    
    @Enumerated(EnumType.STRING)
    private PolicyStatus status;
    
    @Column(columnDefinition = "jsonb")
    private String coverageDetails;  // flexible per type
    
    @CreationTimestamp
    private Instant createdAt;
}
