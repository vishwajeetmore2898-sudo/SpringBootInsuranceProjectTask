package com.test.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.entity.Policy;
import com.test.entity.PolicyDetails;
import com.test.repository.PolicyDetailsRepository;
import com.test.repository.PolicyRepository;
import com.test.service.PolicyService;

@Service
public class PolicyServiceImpl implements PolicyService{

	@Autowired
	private PolicyRepository policyRepository;
	
    @Autowired
    private PolicyDetailsRepository policyDetailsRepository;

	@Override
	public Policy savePolicy(Policy policy) {
		 // Set policy in each term (VERY IMPORTANT)
	    if (policy.getTerms() != null) {
	        policy.getTerms().forEach(term -> term.setPolicy(policy));
	    }

	    // Save policy (will also save terms due to cascade = ALL)
	    Policy savedPolicy = policyRepository.save(policy);
	    
	    PolicyDetails details = new PolicyDetails();
        details.setPolicy(savedPolicy);
        details.setViewCount(0);

        policyDetailsRepository.save(details);

        return savedPolicy;
	}

	
}
