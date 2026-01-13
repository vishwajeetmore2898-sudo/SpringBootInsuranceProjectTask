package com.test.exception;

public class PolicyNotFoundException extends RuntimeException{

	public PolicyNotFoundException(String message) {
		super(message); //calling run time exception 
	}
}
