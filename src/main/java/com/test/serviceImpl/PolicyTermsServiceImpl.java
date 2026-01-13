package com.test.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.entity.PolicyTerms;
import com.test.repository.PolicyTermsRepository;
import com.test.service.PolicyTermsService;

@Service
public class PolicyTermsServiceImpl implements PolicyTermsService{

	@Autowired
	private PolicyTermsRepository policytermsRepository;
	
	@Override
	public PolicyTerms savePolicyTerms(PolicyTerms policyterms) {
		PolicyTerms polyterms =policytermsRepository.save(policyterms);
		return polyterms;
	}

}
