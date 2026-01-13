package com.test.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.test.entity.PolicyCategory;
import com.test.service.PolicyCategoryService;

@RestController
public class PolicyCategoryRestController {

	@Autowired
	private PolicyCategoryService policycategoryService;
	
	@PostMapping("/savePolicyCategory")
	public PolicyCategory savePolicyCategory(@RequestBody PolicyCategory policycategory)
	{
		PolicyCategory policate= policycategoryService.savePolicyCategory(policycategory);
		return policate;
	}
}
