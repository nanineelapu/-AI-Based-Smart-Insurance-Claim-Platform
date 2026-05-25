package com.claimsync.policy.entity;

import javax.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "policy_beneficiaries")
@Data
public class Beneficiary {
    @Id
    @GeneratedValue
    private UUID id;
    
    private UUID policyId;
    private String name;
    private String relationship;
    private BigDecimal sharePercentage;
}
