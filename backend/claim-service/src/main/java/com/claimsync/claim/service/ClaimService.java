package com.claimsync.claim.service;

import com.claimsync.claim.client.AiClient;
import com.claimsync.claim.client.PolicyClient;
import com.claimsync.claim.client.PolicyDto;
import com.claimsync.claim.dto.ClaimDto;
import com.claimsync.claim.entity.*;
import com.claimsync.claim.repository.ClaimHistoryRepository;
import com.claimsync.claim.repository.ClaimRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClaimService {

    private final ClaimRepository claimRepository;
    private final ClaimHistoryRepository claimHistoryRepository;
    private final PolicyClient policyClient;
    // aiClient could be used asynchronously or via a message queue
    // For now, we inject it but won't block claim creation
    private final AiClient aiClient;

    public ClaimDto fileClaim(ClaimDto dto, String customerId) {
        PolicyDto policy = policyClient.getPolicy(dto.getPolicyId());
        
        if (!policy.getCustomerId().equals(UUID.fromString(customerId))) {
            throw new RuntimeException("Policy does not belong to user");
        }
        
        if (!"ACTIVE".equals(policy.getStatus())) {
            throw new RuntimeException("Policy is not active");
        }
        
        if (dto.getClaimedAmount().compareTo(policy.getCoverageAmount()) > 0) {
            throw new RuntimeException("Claimed amount exceeds coverage amount");
        }

        Claim claim = new Claim();
        claim.setClaimNumber("CLM-" + LocalDate.now().getYear() + "-" + (int)(Math.random()*1000000));
        claim.setPolicyId(dto.getPolicyId());
        claim.setCustomerId(UUID.fromString(customerId));
        claim.setType(dto.getType());
        claim.setStatus(ClaimStatus.FILED);
        claim.setDescription(dto.getDescription());
        claim.setClaimedAmount(dto.getClaimedAmount());
        claim.setIncidentDate(dto.getIncidentDate());
        claim.setIncidentLocation(dto.getIncidentLocation());

        Claim savedClaim = claimRepository.save(claim);

        ClaimHistory history = new ClaimHistory();
        history.setClaimId(savedClaim.getId());
        history.setActorId(UUID.fromString(customerId));
        history.setFromStatus(null);
        history.setToStatus(ClaimStatus.FILED);
        history.setNote("Claim filed by customer");
        claimHistoryRepository.save(history);

        // Async AI classification
        CompletableFuture.runAsync(() -> {
            try {
                AiClient.ClassifyRequest req = new AiClient.ClassifyRequest();
                req.setClaimId(savedClaim.getId());
                req.setDescription(savedClaim.getDescription());
                req.setType(savedClaim.getType().name());
                req.setAmount(savedClaim.getClaimedAmount());
                AiClient.ClassifyResponse resp = aiClient.classifyClaim(req);
                
                savedClaim.setSeverity(Severity.valueOf(resp.getSeverity()));
                savedClaim.setAiCategory(resp.getCategory());
                savedClaim.setAiEstimatedPayout(resp.getEstimatedPayout());
                claimRepository.save(savedClaim);
            } catch (Exception e) {
                // Log and ignore for now
                System.err.println("AI classification failed: " + e.getMessage());
            }
        });

        return mapToDto(savedClaim);
    }

    public ClaimDto getClaim(UUID id) {
        return claimRepository.findById(id).map(this::mapToDto).orElseThrow();
    }

    public List<ClaimDto> getCustomerClaims(UUID customerId) {
        return claimRepository.findByCustomerId(customerId).stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public List<ClaimDto> getAssignedClaims(UUID adjusterId) {
        return claimRepository.findByAssignedAdjusterId(adjusterId).stream().map(this::mapToDto).collect(Collectors.toList());
    }
    
    public ClaimDto updateStatus(UUID id, ClaimStatus newStatus, String note, BigDecimal approvedAmount, String actorId) {
        Claim claim = claimRepository.findById(id).orElseThrow();
        
        // Simple state machine validation (can be expanded)
        ClaimStatus oldStatus = claim.getStatus();
        
        claim.setStatus(newStatus);
        if (newStatus == ClaimStatus.APPROVED && approvedAmount != null) {
            claim.setApprovedAmount(approvedAmount);
        }
        
        claim = claimRepository.save(claim);
        
        ClaimHistory history = new ClaimHistory();
        history.setClaimId(claim.getId());
        history.setActorId(UUID.fromString(actorId));
        history.setFromStatus(oldStatus);
        history.setToStatus(newStatus);
        history.setNote(note);
        claimHistoryRepository.save(history);
        
        return mapToDto(claim);
    }

    private ClaimDto mapToDto(Claim claim) {
        ClaimDto dto = new ClaimDto();
        dto.setId(claim.getId());
        dto.setClaimNumber(claim.getClaimNumber());
        dto.setPolicyId(claim.getPolicyId());
        dto.setCustomerId(claim.getCustomerId());
        dto.setAssignedAdjusterId(claim.getAssignedAdjusterId());
        dto.setType(claim.getType());
        dto.setStatus(claim.getStatus());
        dto.setSeverity(claim.getSeverity());
        dto.setDescription(claim.getDescription());
        dto.setClaimedAmount(claim.getClaimedAmount());
        dto.setApprovedAmount(claim.getApprovedAmount());
        dto.setIncidentDate(claim.getIncidentDate());
        dto.setIncidentLocation(claim.getIncidentLocation());
        dto.setFraudRiskScore(claim.getFraudRiskScore());
        dto.setFraudReasoning(claim.getFraudReasoning());
        dto.setAiCategory(claim.getAiCategory());
        dto.setAiEstimatedPayout(claim.getAiEstimatedPayout());
        return dto;
    }
}
