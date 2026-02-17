// Archivo: src/main/java/com/goldstein/gestor/exception/ResourceNotFoundException.java

package com.goldstein.gestor.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Excepción lanzada cuando se intenta acceder a un recurso (ej. Vehículo, Cliente)
 * que no existe en la base de datos.
 *
 * Es capturada por el ApiExceptionHandler para devolver un 404 Not Found.
 */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String resourceName, String fieldName, Object fieldValue) {
        super(String.format("%s no encontrado con %s : '%s'", resourceName, fieldName, fieldValue));
    }
}