package com.claimsync.ai.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.UUID;

@Data
public class ClassifyRequest {
    private UUID claimId;
    private String description;
    private String type;
    private BigDecimal amount;
}
