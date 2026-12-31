package com.school.app.first_proj.ErrorHandler;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;


@ControllerAdvice
public class ErrorHandler {

    @ExceptionHandler
    public ResponseEntity<Map<String,String>> handleException(Exception exc){
        Map<String,String> mp = new HashMap<>();
        mp.put("message", exc.getMessage());

        return new ResponseEntity<>(mp,HttpStatus.BAD_REQUEST);
    }
}
