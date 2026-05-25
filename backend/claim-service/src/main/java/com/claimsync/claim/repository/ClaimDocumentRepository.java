package com.claimsync.claim.repository;

import com.claimsync.claim.entity.ClaimDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface ClaimDocumentRepository extends JpaRepository<ClaimDocument, UUID> {
    List<ClaimDocument> findByClaimId(UUID claimId);
}
