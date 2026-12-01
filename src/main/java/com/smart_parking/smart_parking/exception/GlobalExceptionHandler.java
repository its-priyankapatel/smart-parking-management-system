package com.smart_parking.smart_parking.exception;

import com.smart_parking.smart_parking.dto.ExceptionResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import org.springframework.security.core.AuthenticationException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ExceptionResponse>handleValidationException(IllegalArgumentException exception)
    {
        ExceptionResponse response= new ExceptionResponse(false, exception.getMessage());
      return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ExceptionResponse> handleAccessDeniedException(AccessDeniedException exception)
    {
        ExceptionResponse response = new ExceptionResponse(false, exception.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ExceptionResponse>handleInvalidRequest(HttpMessageNotReadableException exception)
    {
        String message = exception.getMessage();

        if (message != null && message.contains("VehicleType")) {
            message = "Invalid vehicle type. Allowed values: BIKE, SCOOTER, CAR";
        } else {
            message = "Invalid request data";
        }

        ExceptionResponse response=new ExceptionResponse(false, message);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ExceptionResponse> handleAuthenticationException(AuthenticationException exception)
    {
        ExceptionResponse response = new ExceptionResponse(false,"Invalid email or password");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }
}
