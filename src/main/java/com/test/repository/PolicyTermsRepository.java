package com.test.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.test.entity.PolicyTerms;

@Repository
public interface PolicyTermsRepository extends CrudRepository<PolicyTerms, Long>{

}
