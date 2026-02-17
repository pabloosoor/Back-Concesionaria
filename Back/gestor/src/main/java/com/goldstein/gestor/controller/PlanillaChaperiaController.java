// Archivo: src/main/java/com/goldstein/gestor/controller/PlanillaChaperiaController.java
package com.goldstein.gestor.controller;

import com.goldstein.gestor.controller.util.ResponseUtil;
import com.goldstein.gestor.dto.PlanillaChaperiaDTO;
import com.goldstein.gestor.dto.UnidadChaperiaDTO;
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
public class PlanillaChaperiaController {

    private final PlanillaService planillaService;

    @GetMapping("/entradas/{entradaId}/planillas/chaperia")
    public ResponseEntity<PlanillaChaperiaDTO> getPlanillaChaperia(@PathVariable Long entradaId) {
        log.info("Obteniendo planilla de chapería para la entrada {}", entradaId);
        PlanillaChaperiaDTO dto = planillaService.getPlanillaChaperiaPorEntrada(entradaId);
        return ResponseUtil.ok(dto);
    }

    @PutMapping("/planillas/chaperia/{planillaChaperiaId}")
    public ResponseEntity<PlanillaChaperiaDTO> actualizarPlanillaChaperia(
            @PathVariable Long planillaChaperiaId,
            @Valid @RequestBody PlanillaChaperiaDTO planillaDTO) {
        log.info("Actualizando planilla de chapería {}", planillaChaperiaId);
        PlanillaChaperiaDTO actualizada = planillaService.actualizarPlanillaChaperia(planillaChaperiaId, planillaDTO);
        return ResponseUtil.ok(actualizada);
    }

    @PatchMapping("/planillas/chaperia/{planillaChaperiaId}/unidades/{unidadId}")
    public ResponseEntity<UnidadChaperiaDTO> actualizarUnidadChaperia(
            @PathVariable Long planillaChaperiaId,
            @PathVariable Long unidadId,
            @RequestBody UnidadChaperiaDTO unidadUpdateDTO) {
        log.info("Actualizando unidad {} de planilla de chapería {}", unidadId, planillaChaperiaId);
        UnidadChaperiaDTO actualizada = planillaService.actualizarUnidadChaperia(unidadId, unidadUpdateDTO);
        return ResponseUtil.ok(actualizada);
    }
}