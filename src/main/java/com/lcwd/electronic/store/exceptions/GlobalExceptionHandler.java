package com.lcwd.electronic.store.exceptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.validation.ObjectError;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

import org.apache.catalina.connector.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.lcwd.electronic.store.dtos.ApiResponseMessage;

import lombok.extern.java.Log;

public class GlobalExceptionHandler {
    
    private Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponseMessage> resourceNotFoundExceptionHandler(ResourceNotFoundException ex) {
        logger.info("Handling ResourceNotFoundException - "+ex.getMessage());
        
        String message=ex.getMessage();
        ApiResponseMessage responseMessage=ApiResponseMessage.builder()
                                            .message(message)
                                            .success(true)
                                            .status(org.springframework.http.HttpStatus.NOT_FOUND)
                                            .build();
        return new ResponseEntity<>(responseMessage,org.springframework.http.HttpStatus.NOT_FOUND);
    }

    //handle method argument not valid exception
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>>handleMethodArgumentNotValidException(MethodArgumentNotValidException ex){
        List<ObjectError>allErrors=ex.getBindingResult().getAllErrors();
        Map<String,Object>response=new HashMap<>();
        allErrors.stream().forEach(ObjectError->{
            String message=ObjectError.getDefaultMessage();
            String fieldName=((FieldError)ObjectError).getField();
            response.put(fieldName,message);
        });
        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        
    }



    //handle bad api request exception
    @ExceptionHandler(BadApiRequest.class)
    public ResponseEntity<ApiResponseMessage> handleBadApiRequest(BadApiRequest ex) {
        logger.info("Bad Api Request - "+ex.getMessage());
        
        String message=ex.getMessage();
        ApiResponseMessage responseMessage=ApiResponseMessage.builder()
                                            .message(message)
                                            .success(false)
                                            .status(org.springframework.http.HttpStatus.BAD_REQUEST)
                                            .build();
        return new ResponseEntity<>(responseMessage,org.springframework.http.HttpStatus.BAD_REQUEST);
    }
}
