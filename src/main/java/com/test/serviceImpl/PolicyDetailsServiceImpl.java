package com.test.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.entity.Policy;
import com.test.entity.PolicyDetails;
import com.test.exception.PolicyNotFoundException;
import com.test.repository.PolicyDetailsRepository;
import com.test.service.PolicyDetailsService;

@Service
public class PolicyDetailsServiceImpl implements PolicyDetailsService {

    @Autowired
    private PolicyDetailsRepository policyDetailsRepository;

    @Override
    public Policy getPolicyById(Long policyId) {

        PolicyDetails details = policyDetailsRepository
                .findByPolicyPolicyId(policyId)
                .orElseThrow(() -> new PolicyNotFoundException("Policy not found"));

        // Increase view count
        details.setViewCount(details.getViewCount() + 1);
        policyDetailsRepository.save(details);

        return details.getPolicy(); 
    }
}
