package com.test.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

public class PolicyHandlerException {
	
	@ExceptionHandler(value = { PolicyNotFoundException.class })
	public ResponseEntity<Object> handlePolicy(PolicyNotFoundException policyNotFoundException) {
		System.out.println("inside PolicyHanlderException :: handlePolicy 13 line");
		PolicyException policyException = new PolicyException(policyNotFoundException.getMessage());
		System.out.println("inside PolicyHanlderException :: handlePolicy 15 line ");
		// Policy id is not found into database
		return new ResponseEntity<>(policyException, HttpStatus.NOT_FOUND);
	}

}