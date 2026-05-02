package com.hysystem.API.dto.exception;

public class EmployeeNotFoundException extends RuntimeException{

    public EmployeeNotFoundException(Long id){
        super("Empleado con id " + id + " No existente");
    }
}


