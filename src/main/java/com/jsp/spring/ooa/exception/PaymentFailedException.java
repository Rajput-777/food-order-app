package com.jsp.spring.ooa.exception;

public class PaymentFailedException extends RuntimeException{
	public PaymentFailedException(String message) {
		super(message);
	}
}
