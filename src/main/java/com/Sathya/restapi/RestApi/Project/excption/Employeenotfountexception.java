package com.Sathya.restapi.RestApi.Project.excption;

import org.springframework.web.bind.annotation.RestControllerAdvice;


public class Employeenotfountexception  extends RuntimeException{
	public  Employeenotfountexception(String message) {
		super(message);
	}
}
