package com.claimsync.ai.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ClassifyResponse {
    private String severity;
    private String category;
    private String priority;
    private BigDecimal estimatedPayout;
    private String reasoning;
}
