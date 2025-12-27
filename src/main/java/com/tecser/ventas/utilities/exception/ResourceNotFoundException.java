package com.tecser.ventas.utilities.exception;


// Clase personalizada para manejar excepciones de recurso no encontrado
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
