package com.test.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.test.entity.Policy;
import com.test.entity.PolicyDetails;
import com.test.service.PolicyDetailsService;

@RestController
public class PolicyDetailsRestController {

	@Autowired
	private PolicyDetailsService policyDetailsService;
	
	@GetMapping("/getPolicyById/{policyId}")
	public Policy getPolicyById(@PathVariable Long policyId){
	     return policyDetailsService.getPolicyById(policyId);
	}	
}
