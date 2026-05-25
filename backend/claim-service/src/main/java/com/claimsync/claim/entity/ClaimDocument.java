package com.claimsync.claim.entity;

import javax.persistence.*;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "claim_documents")
@Data
public class ClaimDocument {
    @Id
    @GeneratedValue
    private UUID id;
    
    private UUID claimId;
    private String fileName;
    private String fileType;               // PDF, JPG, PNG
    private String storageUrl;             // S3 / local /uploads path
    
    @Enumerated(EnumType.STRING)
    private DocumentType type;
    
    @Column(columnDefinition = "jsonb")
    private String ocrExtracted;  // populated by ai-service
    
    private Long fileSizeBytes;
    private UUID uploadedBy;
    private Instant uploadedAt;
}
