package com.claimsync.claim.controller;

import com.claimsync.claim.dto.ClaimDto;
import com.claimsync.claim.entity.ClaimStatus;
import com.claimsync.claim.service.ClaimService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/claims")
@RequiredArgsConstructor
public class ClaimController {

    private final ClaimService claimService;

    @PostMapping
    public ResponseEntity<ClaimDto> createClaim(@RequestBody ClaimDto dto, @RequestHeader(value = "X-User-Id", required = false, defaultValue = "00000000-0000-0000-0000-000000000000") String customerId) {
        return ResponseEntity.ok(claimService.fileClaim(dto, customerId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClaimDto> getClaim(@PathVariable UUID id) {
        return ResponseEntity.ok(claimService.getClaim(id));
    }

    @GetMapping("/my")
    public ResponseEntity<List<ClaimDto>> getMyClaims(@RequestHeader("X-User-Id") String customerId) {
        return ResponseEntity.ok(claimService.getCustomerClaims(UUID.fromString(customerId)));
    }

    @GetMapping("/assigned")
    public ResponseEntity<List<ClaimDto>> getAssignedClaims(@RequestHeader("X-User-Id") String adjusterId) {
        return ResponseEntity.ok(claimService.getAssignedClaims(UUID.fromString(adjusterId)));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<ClaimDto> updateStatus(
            @PathVariable UUID id,
            @RequestBody Map<String, Object> body,
            @RequestHeader(value = "X-User-Id", required = false, defaultValue = "00000000-0000-0000-0000-000000000000") String actorId) {
        
        ClaimStatus status = ClaimStatus.valueOf((String) body.get("status"));
        String note = (String) body.get("note");
        BigDecimal approvedAmount = null;
        if (body.get("approvedAmount") != null) {
            approvedAmount = new BigDecimal(body.get("approvedAmount").toString());
        }
        
        return ResponseEntity.ok(claimService.updateStatus(id, status, note, approvedAmount, actorId));
    }
}
