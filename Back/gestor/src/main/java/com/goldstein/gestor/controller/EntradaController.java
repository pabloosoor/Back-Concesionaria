// Archivo: src/main/java/com/goldstein/gestor/controller/EntradaController.java
package com.goldstein.gestor.controller;

import com.goldstein.gestor.controller.util.ResponseUtil;
import com.goldstein.gestor.dto.EntradaDTO;
import com.goldstein.gestor.services.EntradaService;
import jakarta.validation.Valid; // Asegúrate de usar Jakarta
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class EntradaController {

    private final EntradaService entradaService;

    /**
     * Obtiene una lista de TODAS las entradas de un vehículo (historial).
     * Permite filtrar por ?activa=true para obtener solo la entrada
     * que está actualmente en el taller.
     *
     * @param vehiculoId ID del vehículo
     * @param activa     (Opcional) Filtra solo la entrada activa.
     * @return ResponseEntity con una Lista de EntradaDTO
     */
    @GetMapping("/vehiculos/{vehiculoId}/entradas")
    // @PreAuthorize("hasAnyRole('ROLE_VENTAS','ROLE_TALLER','ROLE_ADMIN')")
    public ResponseEntity<List<EntradaDTO>> getEntradasPorVehiculo(
            @PathVariable Long vehiculoId,
            @RequestParam(required = false) Boolean activa) {

        log.info("Solicitando entradas para vehículo {}, filtro activa={}", vehiculoId, activa);
        List<EntradaDTO> entradas = entradaService.getEntradasPorVehiculo(vehiculoId, activa);
        return ResponseUtil.ok(entradas);
    }

    /**
     * Endpoint para crear entradas (POST /vehiculos/{vehiculoId}/entradas)
     * FUE ELIMINADO INTENCIONALMENTE.
     *
     * La única forma de crear una Entrada y sus planillas es a través
     * del endpoint transaccional del wizard:
     * POST /api/vehiculos/{vehiculoId}/ingreso-manual
     * (Ese endpoint vive en VehiculoController y llama a VehiculoService)
     */


    /**
     * Actualiza parcialmente los campos de una entrada existente (ej: la descripción).
     *
     * @param entradaId ID de la entrada
     * @param updates   Mapa JSON con los campos a actualizar
     * @return ResponseEntity con EntradaDTO actualizada
     */
    @PatchMapping("/entradas/{entradaId}")
    // @PreAuthorize("hasAnyRole('ROLE_TALLER','ROLE_ADMIN')")
    public ResponseEntity<EntradaDTO> actualizarEntrada(
            @PathVariable Long entradaId,
            @RequestBody Map<String, Object> updates) {
        log.info("Actualizando parcialmente entrada {} con datos: {}", entradaId, updates);
        EntradaDTO actualizada = entradaService.actualizarEntrada(entradaId, updates);
        return ResponseUtil.ok(actualizada);
    }
}