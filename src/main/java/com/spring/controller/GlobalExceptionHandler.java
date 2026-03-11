package com.spring.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.spring.entity.ErrorMobile;
import com.spring.exceptions.MobileIdIsInvalid;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MobileIdIsInvalid.class)
	public ResponseEntity<ErrorMobile> exception(MobileIdIsInvalid e){
		ErrorMobile m=new ErrorMobile(
				HttpStatus.NOT_FOUND.value(),
				"Customer ID not found",
				e.getMessage());

		return new ResponseEntity<ErrorMobile>(m,HttpStatus.NOT_FOUND);
	}	
	
}
