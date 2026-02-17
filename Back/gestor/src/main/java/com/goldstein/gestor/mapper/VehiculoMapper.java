// Archivo: src/main/java/com/goldstein/gestor/mapper/VehiculoMapper.java
package com.goldstein.gestor.mapper;

import com.goldstein.gestor.models.*;
import com.goldstein.gestor.dto.VehiculoDTO;
import com.goldstein.gestor.enums.TipoPlanilla;
import com.goldstein.gestor.models.PlanillaIngreso;
import com.goldstein.gestor.models.PlanillaChaperia;
import com.goldstein.gestor.models.PlanillaObservaciones;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.Comparator; // <-- IMPORT NECESARIO

@Component
public class VehiculoMapper {

    @Autowired private EntradaMapper entradaMapper;
    @Autowired private PlanillaVehiculoMapper planillaVehiculoMapper;
    @Autowired private PlanillaChaperiaMapper planillaChaperiaMapper;
    @Autowired private PlanillaObservacionesMapper planillaObservacionesMapper;
    @Autowired private PlanillaIngresoMapper planillaIngresoMapper;

    public VehiculoDTO toDTO(Vehiculo vehiculo) {
        if (vehiculo == null) return null;
        VehiculoDTO dto = new VehiculoDTO();

        // ... (mapeo de campos simples: id, patente, marca, etc.) ...
        dto.setId(vehiculo.getId());
        dto.setPatente(vehiculo.getPatente());
        dto.setMarca(vehiculo.getMarca());
        dto.setModelo(vehiculo.getModelo());
        dto.setKilometraje(vehiculo.getKilometraje());
        dto.setAnio(vehiculo.getAnio());
        dto.setColor(vehiculo.getColor());
        dto.setCombustible(vehiculo.getCombustible());
        dto.setTitular(vehiculo.getTitular());
        dto.setFechaIngreso(vehiculo.getFechaIngreso());
        dto.setFirmaRecepcionista(vehiculo.getFirmaRecepcionista());
        dto.setCreatedAt(vehiculo.getCreatedAt());
        dto.setUpdatedAt(vehiculo.getUpdatedAt());

        // Cliente
        if (vehiculo.getCliente() != null) {
            dto.setClienteId(vehiculo.getCliente().getId());
        }

        // Estados
        if (vehiculo.getEstadoTaller() != null) {
            dto.setEstadoTallerNombre(vehiculo.getEstadoTaller().getNombre());
        }
        if (vehiculo.getEstadoVentas() != null) {
            dto.setEstadoVentasNombre(vehiculo.getEstadoVentas().getNombre());
        }

        // --- LÓGICA DE PLANILLAS CORREGIDA ---
        if (vehiculo.getEntradas() != null && !vehiculo.getEntradas().isEmpty()) {

            // 1. Encontrar la entrada "activa"
            Entrada entradaActiva = vehiculo.getEntradas().stream()
                    .filter(Entrada::isActiva) // Asume que Entrada tiene boolean isActiva()
                    .findFirst()
                    .orElse(
                            // Fallback: si ninguna está activa, toma la última creada
                            vehiculo.getEntradas().stream()
                                    .max(Comparator.comparing(Entrada::getCreatedAt))
                                    .orElse(null)
                    );

            if (entradaActiva != null) {
                // 2. Mapear la entrada activa
                dto.setEntrada(entradaMapper.toDTO(entradaActiva));

                // 3. Mapear las planillas DE ESA ENTRADA
                if (entradaActiva.getPlanillas() != null) {
                    for (PlanillaVehiculo planilla : entradaActiva.getPlanillas()) {
                        if (planilla instanceof PlanillaIngreso) {
                            dto.setPlanillaIngreso(planillaIngresoMapper.toDTO((PlanillaIngreso) planilla));
                        } else if (planilla instanceof PlanillaChaperia) {
                            dto.setPlanillaChaperia(planillaChaperiaMapper.toDTO((PlanillaChaperia) planilla));
                        } else if (planilla instanceof PlanillaObservaciones) {
                            dto.setPlanillaObservaciones(planillaObservacionesMapper.toDTO((PlanillaObservaciones) planilla));
                        } else if (planilla.getTipoPlanilla() == TipoPlanilla.VEHICULO) {
                            dto.setPlanillaVehiculo(planillaVehiculoMapper.toDTO(planilla));
                        }
                    }
                }
            }
        }
        return dto;
    }

    public Vehiculo toEntity(VehiculoDTO dto) {
        if (dto == null) return null;
        Vehiculo vehiculo = new Vehiculo();
        // ... (mapeo de campos simples: id, patente, marca, etc.) ...
        vehiculo.setId(dto.getId());
        vehiculo.setPatente(dto.getPatente());
        vehiculo.setMarca(dto.getMarca());
        vehiculo.setModelo(dto.getModelo());
        vehiculo.setKilometraje(dto.getKilometraje());
        vehiculo.setAnio(dto.getAnio());
        vehiculo.setColor(dto.getColor());
        vehiculo.setCombustible(dto.getCombustible());
        vehiculo.setTitular(dto.getTitular());
        vehiculo.setFechaIngreso(dto.getFechaIngreso());
        vehiculo.setFirmaRecepcionista(dto.getFirmaRecepcionista());
        vehiculo.setCreatedAt(dto.getCreatedAt());
        vehiculo.setUpdatedAt(dto.getUpdatedAt());

        // Las relaciones (Cliente, Estados) se asignan en el Service.
        // Las Entradas y Planillas se crean/gestionan por separado.

        return vehiculo;
    }
}