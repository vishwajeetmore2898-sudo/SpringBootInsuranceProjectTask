package com.test.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.test.entity.Policy;
import com.test.service.PolicyService;

@RestController
public class PolicyRestController {

	@Autowired
	private PolicyService policyService;
		
	@PostMapping("/savePolicy")
	public Policy savePolicy(@RequestBody Policy policy)
	{
		Policy poli= policyService.savePolicy(policy);
		return poli;
	}
	
}
