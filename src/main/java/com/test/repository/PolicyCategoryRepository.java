package com.test.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.test.entity.PolicyCategory;

@Repository
public interface PolicyCategoryRepository extends CrudRepository<PolicyCategory, Long>{

}
