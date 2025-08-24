package com.mainprofile.ecommerce.exception;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String s) {
        super(s);
    }

    public ResourceNotFoundException(String message, Object id) {
        super(message+ " not found with id: " + id);
    }
}
