// Archivo: src/main/java/com/goldstein/gestor/services/EntradaService.java
package com.goldstein.gestor.services;

import com.goldstein.gestor.dto.EntradaDTO;
import java.util.List;
import java.util.Map;

public interface EntradaService {

    /**
     * Obtiene las entradas asociadas a un vehículo.
     *
     * @param vehiculoId ID del vehículo.
     * @param activa     Si es true, devuelve solo la entrada activa.
     * Si es false o null, devuelve todo el historial.
     * @return Lista de DTOs de Entrada.
     */
    List<EntradaDTO> getEntradasPorVehiculo(Long vehiculoId, Boolean activa);

    /**
     * Actualiza parcialmente la entrada (ej: cambiar la descripción).
     *
     * @param entradaId ID de la entrada a actualizar.
     * @param updates   Mapa con los campos a actualizar.
     * @return El DTO de la Entrada actualizada.
     */
    EntradaDTO actualizarEntrada(Long entradaId, Map<String, Object> updates);

}