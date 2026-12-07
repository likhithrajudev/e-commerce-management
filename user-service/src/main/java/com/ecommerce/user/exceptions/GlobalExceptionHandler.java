package com.ecommerce.user.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.ecommerce.user.annotations.GlobalApiAdvice;

@RestControllerAdvice 
@GlobalApiAdvice 
public class GlobalExceptionHandler {
    public record ErrorResponse(String message) {}

    @ExceptionHandler(UsernameAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleUsernameAlreadyExists(
        UsernameAlreadyExistsException ex
    ) {
        ErrorResponse body = new ErrorResponse(ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(body);
    }
}
