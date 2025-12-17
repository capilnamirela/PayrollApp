package com.app.payrollApp.controller;

import com.app.payrollApp.exceptions.ResourceNotFoundException;
import lombok.Builder;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static org.springframework.http.HttpStatus.BAD_REQUEST;

@RestControllerAdvice
public class RestExceptionHandler {

        @ExceptionHandler(ResourceNotFoundException.class)
        @ResponseStatus(BAD_REQUEST)
        public ErrorResponse handleResourceNotFoundException(ResourceNotFoundException exception) {
            return ErrorResponse.builder()
                    .message(exception.getMessage())
                    .build();
        }

        @Builder
        record ErrorResponse(String message) {
        }
}


