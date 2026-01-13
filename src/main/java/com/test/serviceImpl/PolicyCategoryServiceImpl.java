package com.test.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.entity.PolicyCategory;
import com.test.repository.PolicyCategoryRepository;
import com.test.service.PolicyCategoryService;

@Service
public class PolicyCategoryServiceImpl implements PolicyCategoryService {

	@Autowired
	private PolicyCategoryRepository policycategoryRepository;
	
	@Override
	public PolicyCategory savePolicyCategory(PolicyCategory policycategory)
	{
		PolicyCategory policat= policycategoryRepository.save(policycategory);
		return policat;
	}
}
