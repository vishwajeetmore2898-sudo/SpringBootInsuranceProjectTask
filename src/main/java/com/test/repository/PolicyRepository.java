package com.test.repository;
import org.springframework.stereotype.Repository;

import com.test.entity.Policy;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

    @Repository
    public interface PolicyRepository extends CrudRepository<Policy, Long>{
    	//database 	
    }
