// Archivo: src/main/java/com/goldstein/gestor/exception/ResourceConflictException.java

package com.goldstein.gestor.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Excepción lanzada cuando una operación no puede ser completada debido
 * a un conflicto con el estado actual del recurso (ej. DNI duplicado,
 * intento de borrar un padre con hijos activos).
 *
 * Es capturada por el ApiExceptionHandler para devolver un 409 Conflict.
 */
@ResponseStatus(HttpStatus.CONFLICT)
public class ResourceConflictException extends RuntimeException {

    public ResourceConflictException(String message) {
        super(message);
    }
}