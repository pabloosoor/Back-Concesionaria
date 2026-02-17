// Archivo: src/main/java/com/goldstein/gestor/controller/CatalogoController.java
package com.goldstein.gestor.controller;

import com.goldstein.gestor.controller.util.ResponseUtil;
import com.goldstein.gestor.services.CatalogoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/catalogos")
public class CatalogoController {

    private final CatalogoService catalogoService;

    @GetMapping("/modelos")
    public ResponseEntity<List<String>> getModelos() {
        return ResponseUtil.ok(catalogoService.getModelosVehiculo());
    }

    @GetMapping("/estados-taller")
    public ResponseEntity<List<String>> getEstadosTaller() {
        return ResponseUtil.ok(catalogoService.getEstadosTaller());
    }

    @GetMapping("/estados-ventas")
    public ResponseEntity<List<String>> getEstadosVentas() {
        return ResponseUtil.ok(catalogoService.getEstadosVentas());
    }

    @GetMapping("/tipo-parte")
    public ResponseEntity<List<String>> getTiposParte() {
        return ResponseUtil.ok(catalogoService.getTiposParte());
    }

    @GetMapping("/tipo-planilla")
    public ResponseEntity<List<String>> getTiposPlanilla() {
        return ResponseUtil.ok(catalogoService.getTiposPlanilla());
    }

    @GetMapping("/all")
    public ResponseEntity<Map<String, List<String>>> getAllCatalogos() {
        log.info("Solicitando todos los catálogos");
        return ResponseUtil.ok(catalogoService.getAll());
    }
}