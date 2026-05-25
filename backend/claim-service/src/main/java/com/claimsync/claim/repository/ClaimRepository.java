package com.claimsync.claim.repository;

import com.claimsync.claim.entity.Claim;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface ClaimRepository extends JpaRepository<Claim, UUID> {
    List<Claim> findByCustomerId(UUID customerId);
    List<Claim> findByAssignedAdjusterId(UUID adjusterId);
    Page<Claim> findAll(Pageable pageable);
}
