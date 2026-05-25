package com.claimsync.policy.repository;

import com.claimsync.policy.entity.Policy;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface PolicyRepository extends JpaRepository<Policy, UUID> {
    List<Policy> findByCustomerId(UUID customerId);
}
