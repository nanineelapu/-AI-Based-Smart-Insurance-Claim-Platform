package com.claimsync.user.entity;

import javax.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "users")
@Data
public class User {
    @Id
    @GeneratedValue
    private UUID id;
    
    @Column(unique = true, nullable = false)
    private String email;
    
    private String passwordHash;
    private String fullName;
    private String phone;
    
    @Enumerated(EnumType.STRING)
    private Role role;
    
    private boolean active = true;
    private boolean emailVerified = false;
    
    @CreationTimestamp
    private Instant createdAt;
    
    @UpdateTimestamp
    private Instant updatedAt;
    
    private int tokenVersion = 0;
}
