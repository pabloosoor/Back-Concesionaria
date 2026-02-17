// Archivo: src/main/java/com/goldstein/gestor/services/VehiculoService.java
package com.goldstein.gestor.services;

import com.goldstein.gestor.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface VehiculoService {

    /**
     * Busca vehículos usando la función nativa de Postgres (search_vehiculos).
     */
    Page<VehiculoDTO> buscarVehiculos(
            String modelo,
            String estadoTaller,
            String estadoVentas,
            Boolean conPlanillas,
            Pageable pageable
    );

    /**
     * Obtiene un vehículo por su ID.
     */
    VehiculoDTO obtenerVehiculoPorId(Long vehiculoId);

    /**
     * Crea un nuevo vehículo.
     */
    VehiculoDTO crearVehiculo(VehiculoDTO vehiculoDTO);

    /**
     * Obtiene los KPIs de resumen (usa la función de Postgres get_resumen_vehiculo).
     */
    ResumenVehiculoDTO obtenerResumenVehiculo(Long vehiculoId);

    /**
     * Actualiza el estado (taller o ventas) de un vehículo.
     */
    VehiculoDTO actualizarEstadoVehiculo(Long vehiculoId, UpdateEstadoVehiculoDTO dto);

    /**
     * Ejecuta el "wizard" de ingreso manual.
     * Crea la Entrada y las 4+ Planillas asociadas en una sola transacción.
     */
    IngresoManualResponseDTO realizarIngresoCompleto(Long vehiculoId, IngresoManualRequestDTO ingresoDTO);
}