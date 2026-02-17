// Archivo: src/main/java/com/goldstein/gestor/controller/VehiculoController.java
package com.goldstein.gestor.controller;

import com.goldstein.gestor.controller.util.ResponseUtil;
import com.goldstein.gestor.dto.*;
import com.goldstein.gestor.services.VehiculoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@Slf4j
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/vehiculos")
public class VehiculoController {

    private final VehiculoService vehiculoService;

    @GetMapping
    public ResponseEntity<Page<VehiculoDTO>> listarVehiculos(
            @RequestParam(required = false) String modelo,
            // --- CORREGIDO: Accepts state names as Strings ---
            @RequestParam(required = false) String estadoTaller,
            @RequestParam(required = false) String estadoVentas,
            // ------------------------------------------------
            @RequestParam(required = false) Boolean conPlanillas,
            Pageable pageable
    ) {
        log.info("Listando vehículos con filtros: modelo={}, estadoTaller={}, estadoVentas={}, conPlanillas={}",
                modelo, estadoTaller, estadoVentas, conPlanillas);
        // --- CORREGIDO: Passes Strings directly to service ---
        Page<VehiculoDTO> resultado = vehiculoService.buscarVehiculos(modelo, estadoTaller, estadoVentas, conPlanillas, pageable);
        // ----------------------------------------------------
        return ResponseUtil.ok(resultado);
    }

    // --- obtenerVehiculo, obtenerResumen, crearVehiculo (No changes needed) ---
    @GetMapping("/{vehiculoId}")
    public ResponseEntity<VehiculoDTO> obtenerVehiculo(@PathVariable Long vehiculoId) {
        log.info("Obteniendo detalle de vehículo {}", vehiculoId);
        VehiculoDTO vehiculo = vehiculoService.obtenerVehiculoPorId(vehiculoId);
        return ResponseUtil.ok(vehiculo);
    }

    @GetMapping("/{vehiculoId}/resumen")
    public ResponseEntity<ResumenVehiculoDTO> obtenerResumen(@PathVariable Long vehiculoId) {
        log.info("Obteniendo resumen KPI de vehículo {}", vehiculoId);
        return ResponseUtil.ok(vehiculoService.obtenerResumenVehiculo(vehiculoId));
    }

    @PostMapping
    public ResponseEntity<VehiculoDTO> crearVehiculo(@Valid @RequestBody VehiculoDTO vehiculoDTO) {
        log.info("Creando nuevo vehículo: {}", vehiculoDTO);
        VehiculoDTO creado = vehiculoService.crearVehiculo(vehiculoDTO);
        return ResponseUtil.buildCreatedResponse(creado.getId(), creado);
    }

    // --- actualizarEstadoVehiculo (Corrected) ---
    /**
     * Updates the workshop or sales status of a vehicle.
     * Accepts a JSON body with the IDs of the new states.
     * Example Body: { "estadoTallerId": 1, "estadoVentasId": 3 }
     *
     * @param vehiculoId ID of the vehicle
     * @param updateDto  DTO containing the IDs of the new states.
     * @return Updated VehiculoDTO
     */
    @PatchMapping("/{vehiculoId}/estado")
    public ResponseEntity<VehiculoDTO> actualizarEstadoVehiculo(
            @PathVariable Long vehiculoId,
            // --- CORREGIDO: Accepts the specific DTO ---
            @Valid @RequestBody UpdateEstadoVehiculoDTO updateDto
            // ------------------------------------------
    ) {
        log.info("Actualizando estado de vehículo {} con DTO {}", vehiculoId, updateDto);
        // --- CORREGIDO: Passes DTO directly to service ---
        VehiculoDTO actualizado = vehiculoService.actualizarEstadoVehiculo(vehiculoId, updateDto);
        // -----------------------------------------------
        return ResponseUtil.ok(actualizado);
    }

    @PostMapping("/{vehiculoId}/ingreso-manual")
    public ResponseEntity<IngresoManualResponseDTO> realizarIngresoManual(
            @PathVariable Long vehiculoId,
            @Valid @RequestBody IngresoManualRequestDTO ingresoDTO
    ) {
        log.info("Iniciando ingreso manual completo para vehículo {}", vehiculoId);
        IngresoManualResponseDTO response = vehiculoService.realizarIngresoCompleto(vehiculoId, ingresoDTO);
        log.info("Ingreso manual completado para vehículo {}. IDs creados: {}", vehiculoId, response);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}