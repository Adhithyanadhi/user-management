package com.ambitious.coder.user_management.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.ambitious.coder.user_management.dto.Response;

@RestControllerAdvice
public class ControllerExceptionHandler{

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<Response> handleBadRequest(BadRequestException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new Response(ex.getMessage(), null));
    }


    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Response> hanldeNotFound(NotFoundException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Response(ex.getMessage(), null));
    }
}