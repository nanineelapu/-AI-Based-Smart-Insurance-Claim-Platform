package com.claimsync.claim.client;

import lombok.Data;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.math.BigDecimal;
import java.util.UUID;

@FeignClient(name = "ai-service")
public interface AiClient {

    @Data
    class ClassifyRequest {
        private UUID claimId;
        private String description;
        private String type;
        private BigDecimal amount;
    }

    @Data
    class ClassifyResponse {
        private String severity;
        private String category;
        private String priority;
        private BigDecimal estimatedPayout;
        private String reasoning;
    }

    @PostMapping("/api/ai/classify")
    ClassifyResponse classifyClaim(@RequestBody ClassifyRequest request);
}
