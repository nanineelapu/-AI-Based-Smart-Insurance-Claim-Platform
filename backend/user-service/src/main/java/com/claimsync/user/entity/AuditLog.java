package com.claimsync.user.entity;

import javax.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "audit_logs")
@Data
public class AuditLog {
    @Id
    @GeneratedValue
    private UUID id;
    
    private UUID userId;
    private String action; // LOGIN, LOGOUT, PASSWORD_RESET, ROLE_CHANGE
    private String ipAddress;
    private String userAgent;
    
    @Column(columnDefinition = "jsonb")
    private String metadata;
    
    @CreationTimestamp
    private Instant createdAt;
}
