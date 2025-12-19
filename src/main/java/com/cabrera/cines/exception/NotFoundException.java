package com.cabrera.cines.exception;

public class NotFoundException extends RuntimeException{
    public NotFoundException (String mensaje) {
        super(mensaje);
    }
}
