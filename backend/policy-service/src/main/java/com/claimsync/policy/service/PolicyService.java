package com.claimsync.policy.service;

import com.claimsync.policy.client.UserClient;
import com.claimsync.policy.dto.CoverageCheckResponse;
import com.claimsync.policy.dto.PolicyDto;
import com.claimsync.policy.entity.Policy;
import com.claimsync.policy.entity.PolicyStatus;
import com.claimsync.policy.repository.PolicyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PolicyService {
    private final PolicyRepository policyRepository;
    private final UserClient userClient;

    public PolicyDto createPolicy(PolicyDto dto, String agentId) {
        // Verify customer exists
        userClient.getUserById(dto.getCustomerId());

        Policy policy = new Policy();
        policy.setPolicyNumber("POL-" + LocalDate.now().getYear() + "-" + (int)(Math.random()*1000000));
        policy.setCustomerId(dto.getCustomerId());
        policy.setAgentId(UUID.fromString(agentId));
        policy.setType(dto.getType());
        policy.setCoverageAmount(dto.getCoverageAmount());
        policy.setPremium(dto.getPremium());
        policy.setDeductible(dto.getDeductible());
        policy.setStartDate(dto.getStartDate());
        policy.setEndDate(dto.getEndDate());
        policy.setStatus(PolicyStatus.ACTIVE);
        policy.setCoverageDetails(dto.getCoverageDetails());

        policy = policyRepository.save(policy);
        return mapToDto(policy);
    }

    public PolicyDto getPolicy(UUID id) {
        return policyRepository.findById(id).map(this::mapToDto).orElseThrow();
    }

    public List<PolicyDto> getCustomerPolicies(UUID customerId) {
        return policyRepository.findByCustomerId(customerId).stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public PolicyDto updateStatus(UUID id, PolicyStatus status) {
        Policy policy = policyRepository.findById(id).orElseThrow();
        policy.setStatus(status);
        return mapToDto(policyRepository.save(policy));
    }

    public CoverageCheckResponse checkCoverage(UUID id, BigDecimal claimAmount) {
        Policy policy = policyRepository.findById(id).orElseThrow();
        boolean covered = claimAmount.compareTo(policy.getCoverageAmount()) <= 0;
        BigDecimal payable = claimAmount.subtract(policy.getDeductible());
        if (payable.compareTo(BigDecimal.ZERO) < 0) payable = BigDecimal.ZERO;

        return CoverageCheckResponse.builder()
                .covered(covered)
                .deductible(policy.getDeductible())
                .payable(covered ? payable : BigDecimal.ZERO)
                .build();
    }

    private PolicyDto mapToDto(Policy policy) {
        PolicyDto dto = new PolicyDto();
        dto.setId(policy.getId());
        dto.setPolicyNumber(policy.getPolicyNumber());
        dto.setCustomerId(policy.getCustomerId());
        dto.setAgentId(policy.getAgentId());
        dto.setType(policy.getType());
        dto.setCoverageAmount(policy.getCoverageAmount());
        dto.setPremium(policy.getPremium());
        dto.setDeductible(policy.getDeductible());
        dto.setStartDate(policy.getStartDate());
        dto.setEndDate(policy.getEndDate());
        dto.setStatus(policy.getStatus());
        dto.setCoverageDetails(policy.getCoverageDetails());
        return dto;
    }
}
