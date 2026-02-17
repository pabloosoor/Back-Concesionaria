// Archivo: src/main/java/com/goldstein/gestor/mapper/PlanillaVehiculoMapper.java
package com.goldstein.gestor.mapper;

import com.goldstein.gestor.dto.PlanillaVehiculoDTO;
import com.goldstein.gestor.models.PlanillaVehiculo;
import org.springframework.stereotype.Component;

@Component
public class PlanillaVehiculoMapper {

    public PlanillaVehiculoDTO toDTO(PlanillaVehiculo entity) {
        if (entity == null) return null;

        PlanillaVehiculoDTO dto = new PlanillaVehiculoDTO();
        dto.setId(entity.getId());
        dto.setFechaCreacion(entity.getFechaCreacion());
        dto.setCreadoPor(entity.getCreadoPor());
        dto.setObservacionGeneral(entity.getObservacionGeneral());
        dto.setEstado(entity.getEstado());

        // --- LÓGICA CORREGIDA ---
        // El DTO necesita saber el vehículoId, así que subimos 2 niveles
        if (entity.getEntrada() != null && entity.getEntrada().getVehiculo() != null) {
            dto.setVehiculoId(entity.getEntrada().getVehiculo().getId());
        }
        // ------------------------

        if (entity.getTipoPlanilla() != null) {
            dto.setTipoPlanilla(entity.getTipoPlanilla());
        }

        // TODO: Mapear la lista 'itemsVerificacion'

        return dto;
    }

    public PlanillaVehiculo toEntityBase(PlanillaVehiculoDTO dto) {
        if (dto == null) return null;
        PlanillaVehiculo entity = new PlanillaVehiculo(); // Legal (no es abstract)
        updateEntityFromDto(entity, dto);

        // TODO: Mapear la lista 'itemsVerificacion'

        return entity;
    }

    public void updateEntityFromDto(PlanillaVehiculo entity, PlanillaVehiculoDTO dto) {
        entity.setFechaCreacion(dto.getFechaCreacion());
        entity.setCreadoPor(dto.getCreadoPor());
        entity.setObservacionGeneral(dto.getObservacionGeneral());
        entity.setEstado(dto.getEstado());
        // La Entrada se asigna en el Service
    }
}