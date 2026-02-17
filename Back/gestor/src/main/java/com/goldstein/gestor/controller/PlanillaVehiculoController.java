// Archivo: src/main/java/com/goldstein/gestor/controller/PlanillaVehiculoController.java
package com.goldstein.gestor.controller;

import com.goldstein.gestor.controller.util.ResponseUtil;
import com.goldstein.gestor.dto.ItemVerificacionDTO;
import com.goldstein.gestor.dto.PlanillaVehiculoDTO;
import com.goldstein.gestor.services.PlanillaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Slf4j
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class PlanillaVehiculoController {

    private final PlanillaService planillaService;

    @GetMapping("/entradas/{entradaId}/planillas/vehiculo")
    public ResponseEntity<PlanillaVehiculoDTO> getPlanillaVehiculo(@PathVariable Long entradaId) {
        log.info("Obteniendo planilla de vehículo para la entrada {}", entradaId);
        PlanillaVehiculoDTO dto = planillaService.getPlanillaVehiculoPorEntrada(entradaId);
        return ResponseUtil.ok(dto);
    }

    @PutMapping("/planillas/vehiculo/{planillaVehiculoId}")
    public ResponseEntity<PlanillaVehiculoDTO> actualizarPlanillaVehiculo(
            @PathVariable Long planillaVehiculoId,
            @Valid @RequestBody PlanillaVehiculoDTO planillaDTO) {
        log.info("Actualizando planilla de vehículo {}", planillaVehiculoId);
        PlanillaVehiculoDTO actualizada = planillaService.actualizarPlanillaVehiculo(planillaVehiculoId, planillaDTO);
        return ResponseUtil.ok(actualizada);
    }

    @PatchMapping("/planillas/vehiculo/{planillaVehiculoId}/items/{itemId}")
    public ResponseEntity<ItemVerificacionDTO> actualizarItemVerificacion(
            @PathVariable Long planillaVehiculoId,
            @PathVariable Long itemId,
            @RequestBody ItemVerificacionDTO itemUpdateDTO) {
        log.info("Actualizando item {} de planilla de vehículo {}", itemId, planillaVehiculoId);
        ItemVerificacionDTO actualizado = planillaService.actualizarItemVerificacion(itemId, itemUpdateDTO);
        return ResponseUtil.ok(actualizado);
    }
}