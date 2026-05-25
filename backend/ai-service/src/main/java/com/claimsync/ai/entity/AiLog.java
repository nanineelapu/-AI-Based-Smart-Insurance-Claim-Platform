package com.claimsync.ai.entity;

import javax.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "ai_logs")
@Data
public class AiLog {
    @Id
    @GeneratedValue
    private UUID id;
    
    private String operation;         // CLASSIFY, FRAUD, OCR, VISION_DAMAGE, SUMMARIZE, PREDICT
    private UUID claimId;             // nullable
    
    @Column(columnDefinition = "jsonb")
    private String request;
    
    @Column(columnDefinition = "jsonb")
    private String response;
    
    private Long latencyMs;
    private String modelVersion;
    
    @CreationTimestamp
    private Instant createdAt;
}
