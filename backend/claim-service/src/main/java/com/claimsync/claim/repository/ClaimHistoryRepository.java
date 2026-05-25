package com.claimsync.claim.repository;

import com.claimsync.claim.entity.ClaimHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface ClaimHistoryRepository extends JpaRepository<ClaimHistory, UUID> {
    List<ClaimHistory> findByClaimIdOrderByCreatedAtDesc(UUID claimId);
}
