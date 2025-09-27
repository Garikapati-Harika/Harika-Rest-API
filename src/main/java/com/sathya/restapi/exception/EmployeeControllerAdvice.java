package com.sathya.restapi.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sathya.restapi.models.APIErrorResponse;

@RestControllerAdvice
public class EmployeeControllerAdvice {
	//EmployeeNotFoundException
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<APIErrorResponse> handleNotFound(EmployeeNotFoundException ex)
	{
		APIErrorResponse apiErrorResponse=new APIErrorResponse();
		apiErrorResponse.setStatuscode(HttpStatus.NOT_FOUND.value());
		apiErrorResponse.setDatetime(LocalDateTime.now());
		apiErrorResponse.setMessage(ex.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
		                     .header("Exception info","The employee Data is not found")
		                     .body(apiErrorResponse);
	}
	//IllegalDepartmentArgumentException
	@ExceptionHandler(IllegalDepartmentArgumentException.class)
	public ResponseEntity<APIErrorResponse> handleNotFound(IllegalDepartmentArgumentException e)
	{
		APIErrorResponse apiErrorResponse=new APIErrorResponse();
		apiErrorResponse.setStatuscode(HttpStatus.BAD_REQUEST.value());
		apiErrorResponse.setDatetime(LocalDateTime.now());
		apiErrorResponse.setMessage(e.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
		                     .header("Exception info","The employee Data is not found")
		                     .body(apiErrorResponse);
	}
		                     
		                    
    @ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String,String>> handleNotFound(MethodArgumentNotValidException me)
	{
		Map<String, String> errors=new HashMap<>();
		me.getBindingResult()
		  .getFieldErrors()
		  .forEach(error->{
			  String fieldName=((FieldError) error).getField();
			  String msg=error.getDefaultMessage();
			  errors.put(fieldName,msg);
		  });
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
		                     .header("info","The employee Data is not found")
		                     .body(errors);
	}
}
