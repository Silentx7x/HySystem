package com.hysystem.API.dto.exception;

public class EmailAlreadyExistsException extends RuntimeException{
    public EmailAlreadyExistsException(String email){
        super("El email " + email + " ya existe.");
    }
}
