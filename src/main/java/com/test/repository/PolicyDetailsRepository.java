package com.test.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.test.entity.PolicyDetails;

@Repository
public interface PolicyDetailsRepository extends CrudRepository<PolicyDetails, Long> {

    Optional<PolicyDetails> findByPolicyPolicyId(Long policyId);
}
