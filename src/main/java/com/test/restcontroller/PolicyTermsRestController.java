package com.test.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.test.entity.PolicyTerms;
import com.test.service.PolicyTermsService;

@RestController
public class PolicyTermsRestController {

	@Autowired
	private PolicyTermsService policytermsService;
	
	@PostMapping("/savePolicyTerms")
	public PolicyTerms savePolicyTerms(@RequestBody PolicyTerms policyterms)
	{
		PolicyTerms policyterm =policytermsService.savePolicyTerms(policyterms);
		
		return policyterm;
	}
}
