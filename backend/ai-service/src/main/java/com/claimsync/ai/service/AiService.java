package com.claimsync.ai.service;

import com.claimsync.ai.dto.ClassifyRequest;
import com.claimsync.ai.dto.ClassifyResponse;
import com.claimsync.ai.entity.AiLog;
import com.claimsync.ai.repository.AiLogRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AiService {

    private final WebClient geminiWebClient;
    private final AiLogRepository aiLogRepository;
    private final ObjectMapper objectMapper;

    @Value("${gemini.model}")
    private String model;

    public ClassifyResponse classifyClaim(ClassifyRequest request) {
        long start = System.currentTimeMillis();
        
        String prompt = String.format("""
            You are an insurance claim triage AI. Analyze this claim and return JSON only.

            Claim Type: %s
            Description: %s
            Claimed Amount: $%s

            Return:
            {
              "severity": "MINOR|MODERATE|MAJOR|CATASTROPHIC",
              "category": "specific sub-category",
              "priority": "LOW|MEDIUM|HIGH|URGENT",
              "estimatedPayout": <number>,
              "complexityScore": <1-10>,
              "reasoning": "Brief justification under 200 words"
            }
            """, request.getType(), request.getDescription(), request.getAmount());

        Map<String, Object> requestBody = Map.of(
            "contents", List.of(
                Map.of("parts", List.of(Map.of("text", prompt)))
            ),
            "generationConfig", Map.of(
                "temperature", 0.3,
                "responseMimeType", "application/json"
            )
        );

        try {
            JsonNode responseNode = geminiWebClient.post()
                .uri("/{model}:generateContent", model)
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(JsonNode.class)
                .block();

            String jsonText = responseNode.at("/candidates/0/content/parts/0/text").asText();
            ClassifyResponse response = objectMapper.readValue(jsonText, ClassifyResponse.class);

            AiLog log = new AiLog();
            log.setOperation("CLASSIFY");
            log.setClaimId(request.getClaimId());
            log.setRequest(objectMapper.writeValueAsString(requestBody));
            log.setResponse(jsonText);
            log.setLatencyMs(System.currentTimeMillis() - start);
            log.setModelVersion(model);
            aiLogRepository.save(log);

            return response;
        } catch (Exception e) {
            // fallback
            ClassifyResponse fallback = new ClassifyResponse();
            fallback.setSeverity("MODERATE");
            fallback.setCategory("UNKNOWN");
            fallback.setPriority("MEDIUM");
            fallback.setEstimatedPayout(request.getAmount());
            fallback.setReasoning("Fallback triggered due to error: " + e.getMessage());
            return fallback;
        }
    }
}
