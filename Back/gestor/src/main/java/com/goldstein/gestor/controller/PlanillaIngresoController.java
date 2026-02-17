// Archivo: src/main/java/com/goldstein/gestor/controller/PlanillaIngresoController.java
package com.goldstein.gestor.controller;

import com.goldstein.gestor.controller.util.ResponseUtil;
import com.goldstein.gestor.dto.EquipamientoItemDTO;
import com.goldstein.gestor.dto.PlanillaIngresoDTO;
import com.goldstein.gestor.services.PlanillaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class PlanillaIngresoController {

    private final PlanillaService planillaService;

    @GetMapping("/entradas/{entradaId}/planillas/ingreso")
    public ResponseEntity<PlanillaIngresoDTO> getPlanillaIngreso(@PathVariable Long entradaId) {
        log.info("Obteniendo planilla de ingreso para la entrada {}", entradaId);
        PlanillaIngresoDTO dto = planillaService.getPlanillaIngresoPorEntrada(entradaId);
        return ResponseUtil.ok(dto);
    }

    @PutMapping("/planillas/ingreso/{planillaIngresoId}")
    public ResponseEntity<PlanillaIngresoDTO> actualizarPlanillaIngreso(
            @PathVariable Long planillaIngresoId,
            @Valid @RequestBody PlanillaIngresoDTO planillaIngresoDTO) {
        log.info("Actualizando planilla de ingreso {}", planillaIngresoId);
        PlanillaIngresoDTO actualizada = planillaService.actualizarPlanillaIngreso(planillaIngresoId, planillaIngresoDTO);
        return ResponseUtil.ok(actualizada);
    }

    @PatchMapping("/planillas/ingreso/{planillaIngresoId}/equipamiento")
    public ResponseEntity<PlanillaIngresoDTO> actualizarEquipamiento(
            @PathVariable Long planillaIngresoId,
            @RequestBody List<EquipamientoItemDTO> equipamiento) {
        log.info("Actualizando equipamiento para planilla de ingreso {}", planillaIngresoId);
        PlanillaIngresoDTO actualizada = planillaService.actualizarEquipamiento(planillaIngresoId, equipamiento);
        return ResponseUtil.ok(actualizada);
    }
}