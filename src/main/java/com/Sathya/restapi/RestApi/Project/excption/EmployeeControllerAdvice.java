package com.Sathya.restapi.RestApi.Project.excption;

import java.time.LocalDateTime;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.Sathya.restapi.RestApi.Project.models.Apierrorresponse;

@RestControllerAdvice
public class EmployeeControllerAdvice {

    @ExceptionHandler(Employeenotfountexception.class)
    public ResponseEntity<Apierrorresponse> handlenotfound(Employeenotfountexception ex){
        Apierrorresponse apierrorresponse = new Apierrorresponse();
        apierrorresponse.setStatuscode(HttpStatus.NOT_FOUND.value());
        apierrorresponse.setMessage(ex.getMessage());
        apierrorresponse.setDateTime(LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                             .header("error info", "the Employee not Found")
                             .body(apierrorresponse);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Apierrorresponse> illegaldepartmentArgumentException(IllegalArgumentException ex){
        Apierrorresponse apierrorresponse = new Apierrorresponse();
        apierrorresponse.setStatuscode(HttpStatus.BAD_REQUEST.value());
        apierrorresponse.setMessage(ex.getMessage());
        apierrorresponse.setDateTime(LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                             .header("error info", "the Employee not Found")
                              .body(apierrorresponse);
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity <Map<String, String>> handLeValidationExceptions (MethodArgumentNotValidException ex) {
    	Map<String, String> errors = new  HashMap<>();
    	 ex.getBindingResult() 
    	 .getFieldErrors()
    	 .forEach(error -> {
    		  String fieldName = ((FieldError) error).getField();
    		  String message = error.getDefaultMessage(); errors.put(fieldName, message);
    				  
    	 }
    				  );
    		  
    	 
    	 return ResponseEntity.status (HttpStatus. BAD_REQUEST)
    			 .header("error info", "vaidations are fail") 
    			 .body(errors);
    	 

    	

    }
}
    

 


    
   


