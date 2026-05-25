package com.claimsync.claim.entity;

import javax.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "claim_comments")
@Data
public class ClaimComment {
    @Id
    @GeneratedValue
    private UUID id;
    
    private UUID claimId;
    private UUID authorId;
    
    @Column(columnDefinition = "TEXT")
    private String content;
    
    private boolean internalOnly;          // adjuster-only notes
    
    @CreationTimestamp
    private Instant createdAt;
}
