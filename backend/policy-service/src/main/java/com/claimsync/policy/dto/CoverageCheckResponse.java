package com.claimsync.policy.dto;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Builder
public class CoverageCheckResponse {
    private boolean covered;
    private BigDecimal deductible;
    private BigDecimal payable;
}
