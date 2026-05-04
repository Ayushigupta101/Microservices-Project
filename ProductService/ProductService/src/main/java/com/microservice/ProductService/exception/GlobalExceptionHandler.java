package com.microservice.ProductService.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.microservice.ProductService.model.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {


    @ExceptionHandler(ProductServiceException.class)
    public ResponseEntity<ErrorResponse> handleProductServiceException(ProductServiceException exception)
    {
       return new ResponseEntity<>(ErrorResponse.builder()
               .errorMessage(exception.getMessage())
               .errorCode(exception.getErrorCode())
               .build(), HttpStatus.NOT_FOUND);

    }
}
