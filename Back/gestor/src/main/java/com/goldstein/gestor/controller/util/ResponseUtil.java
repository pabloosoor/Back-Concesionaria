package com.goldstein.gestor.controller.util;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.Map;

/**
 * Utilidad para construir respuestas HTTP estándar de manera uniforme en toda la API.
 * Centraliza la creación de respuestas como 201 Created, 200 OK, etc.
 */
public final class ResponseUtil {

    private ResponseUtil() {
        // Clase de utilidad: evita instanciación
    }

    /**
     * Construye una respuesta HTTP 201 Created con el header Location y el body.
     *
     * @param id   ID del recurso recién creado
     * @param body DTO o entidad devuelta al cliente
     */
    public static <T> ResponseEntity<T> buildCreatedResponse(Object id, T body) {
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(id)
                .toUri();
        return ResponseEntity.created(location).body(body);
    }

    /**
     * Versión alternativa que permite especificar un path base.
     */
    public static <T> ResponseEntity<T> buildCreatedResponse(String basePath, Object id, T body) {
        URI location = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path(basePath + "/{id}")
                .buildAndExpand(id)
                .toUri();
        return ResponseEntity.created(location).body(body);
    }

    /**
     * Devuelve una respuesta HTTP 200 OK con un body.
     */
    public static <T> ResponseEntity<T> ok(T body) {
        return ResponseEntity.ok(body);
    }

    /**
     * Devuelve una respuesta HTTP 204 No Content.
     */
    public static ResponseEntity<Void> noContent() {
        return ResponseEntity.noContent().build();
    }

    /**
     * Devuelve una respuesta con un mensaje simple, útil para respuestas de confirmación.
     */
    public static ResponseEntity<Map<String, String>> message(HttpStatus status, String mensaje) {
        return ResponseEntity.status(status).body(Map.of("mensaje", mensaje));
    }
}
