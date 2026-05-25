package com.claimsync.claim.repository;

import com.claimsync.claim.entity.ClaimComment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface ClaimCommentRepository extends JpaRepository<ClaimComment, UUID> {
    List<ClaimComment> findByClaimIdOrderByCreatedAtDesc(UUID claimId);
}
