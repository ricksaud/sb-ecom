package com.ecommerce.sb_ecom.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

//Centralizing way of handling all the exceptions
@RestControllerAdvice // intercept any exception thrown by any controller in the application
public class MyGlobalExceptionHandling {



    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, List<String>>> handleValidationException(
            MethodArgumentNotValidException e) {

        Map<String, List<String>> errors = new HashMap<>();

        // Your implementation goes here
        e.getBindingResult().getFieldErrors().forEach(error->{
                    String fieldName = error.getField();
                    String message = error.getDefaultMessage();

                }

        );

        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }





    @ExceptionHandler(APIException.class)
    public ResponseEntity<String> myAPIException(APIException e){
        String message = e.getMessage();
        return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
    }


}
