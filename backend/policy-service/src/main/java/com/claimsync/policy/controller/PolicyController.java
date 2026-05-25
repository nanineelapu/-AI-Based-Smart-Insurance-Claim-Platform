package com.claimsync.policy.controller;

import com.claimsync.policy.dto.CoverageCheckResponse;
import com.claimsync.policy.dto.PolicyDto;
import com.claimsync.policy.entity.PolicyStatus;
import com.claimsync.policy.service.PolicyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/policies")
@RequiredArgsConstructor
public class PolicyController {

    private final PolicyService policyService;

    @PostMapping
    public ResponseEntity<PolicyDto> createPolicy(@RequestBody PolicyDto dto, @RequestHeader(value = "X-User-Id", required = false, defaultValue = "00000000-0000-0000-0000-000000000000") String agentId) {
        return ResponseEntity.ok(policyService.createPolicy(dto, agentId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PolicyDto> getPolicy(@PathVariable UUID id) {
        return ResponseEntity.ok(policyService.getPolicy(id));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<PolicyDto>> getCustomerPolicies(@PathVariable UUID customerId) {
        return ResponseEntity.ok(policyService.getCustomerPolicies(customerId));
    }

    @GetMapping("/my")
    public ResponseEntity<List<PolicyDto>> getMyPolicies(@RequestHeader("X-User-Id") String customerId) {
        return ResponseEntity.ok(policyService.getCustomerPolicies(UUID.fromString(customerId)));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<PolicyDto> updateStatus(@PathVariable UUID id, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(policyService.updateStatus(id, PolicyStatus.valueOf(body.get("status"))));
    }

    @GetMapping("/{id}/coverage-check")
    public ResponseEntity<CoverageCheckResponse> checkCoverage(@PathVariable UUID id, @RequestParam BigDecimal claimAmount) {
        return ResponseEntity.ok(policyService.checkCoverage(id, claimAmount));
    }
}
