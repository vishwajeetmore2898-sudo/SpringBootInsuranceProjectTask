package com.test.exception;

public class PolicyException {
	private final String message;

	public PolicyException(String message) {
		System.out.println("PolicyException >>>"+message);
		this.message = message;
	}

	public String getMessage() {
		return message;
	}


}
