package com.spring.exceptions;

public class MobileIdIsInvalid extends RuntimeException{

	public MobileIdIsInvalid(String message) {
		super(message);
	}
}
