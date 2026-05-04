package com.microservice.ProductService.exception;


import lombok.Data;

@Data

public class ProductServiceException extends RuntimeException{

    public String errorCode;

    public ProductServiceException(String message, String errorCode)
    {
        super(message);
        this.errorCode = errorCode;
    }
}
