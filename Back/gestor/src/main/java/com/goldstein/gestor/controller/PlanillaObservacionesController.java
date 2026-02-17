// Archivo: src/main/java/com/goldstein/gestor/controller/PlanillaObservacionesController.java
package com.goldstein.gestor.controller;

import com.goldstein.gestor.controller.util.ResponseUtil;
import com.goldstein.gestor.dto.ObservacionDTO;
import com.goldstein.gestor.dto.PlanillaObservacionesDTO;
import com.goldstein.gestor.services.ObservacionService;
import com.goldstein.gestor.services.PlanillaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class PlanillaObservacionesController {

    private final PlanillaService planillaService;
    private final ObservacionService observacionService;

    @GetMapping("/entradas/{entradaId}/planillas/observaciones")
    public ResponseEntity<PlanillaObservacionesDTO> getPlanillaObservaciones(@PathVariable Long entradaId) {
        log.info("Obteniendo planilla de observaciones para la entrada {}", entradaId);
        return ResponseUtil.ok(planillaService.getPlanillaObservacionesPorEntrada(entradaId));
    }

    @PostMapping("/planillas/observaciones/{planillaObservacionesId}/observaciones")
    public ResponseEntity<ObservacionDTO> agregarObservacion(
            @PathVariable Long planillaObservacionesId,
            @Valid @RequestBody ObservacionDTO observacionDTO) {
        log.info("Agregando observación a planilla {}", planillaObservacionesId);
        ObservacionDTO creada = observacionService.crearObservacion(planillaObservacionesId, observacionDTO);
        // Usamos la versión con path base porque el recurso se crea en /api/observaciones/{id}
        return ResponseUtil.buildCreatedResponse("/api/observaciones", creada.getId(), creada);
    }

    @PutMapping("/observaciones/{observacionId}")
    public ResponseEntity<ObservacionDTO> actualizarObservacion(
            @PathVariable Long observacionId,
            @Valid @RequestBody ObservacionDTO observacionDTO) {
        log.info("Actualizando observación {}", observacionId);
        return ResponseUtil.ok(observacionService.actualizarObservacion(observacionId, observacionDTO));
    }

    @PatchMapping("/observaciones/{observacionId}/resolver")
    public ResponseEntity<Void> resolverObservacion(@PathVariable Long observacionId) {
        log.info("Marcando como resuelta la observación {}", observacionId);
        observacionService.resolverObservacion(observacionId);
        return ResponseUtil.noContent();
    }

    @DeleteMapping("/observaciones/{observacionId}")
    public ResponseEntity<Map<String, String>> eliminarObservacion(@PathVariable Long observacionId) {
        log.info("Eliminando observación {}", observacionId);
        observacionService.eliminarObservacion(observacionId);
        return ResponseUtil.message(HttpStatus.OK, "Observación eliminada correctamente.");
    }

    @PostMapping("/planillas/observaciones/{planillaObservacionesId}/recalcular-estado-venta")
    public ResponseEntity<Map<String, String>> recalcularEstadoVenta(@PathVariable Long planillaObservacionesId) {
        log.info("Solicitando recálculo de estado de venta para planilla {}", planillaObservacionesId);
        planillaService.recalcularEstadoVentaDesdeObservaciones(planillaObservacionesId);
        // Devolvemos un mensaje de confirmación de la acción
        return ResponseUtil.message(HttpStatus.OK, "El recálculo de estado de venta ha sido procesado.");
    }
}