package com.claimsync.claim.entity;

import javax.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "claim_history")
@Data
public class ClaimHistory {
    @Id
    @GeneratedValue
    private UUID id;
    
    private UUID claimId;
    private UUID actorId;
    
    @Enumerated(EnumType.STRING)
    private ClaimStatus fromStatus;
    
    @Enumerated(EnumType.STRING)
    private ClaimStatus toStatus;
    
    @Column(columnDefinition = "TEXT")
    private String note;
    
    @CreationTimestamp
    private Instant createdAt;
}
