package com.goldstein.gestor.mapper;

import com.goldstein.gestor.dto.PlanillaObservacionesDTO;
import com.goldstein.gestor.dto.PlanillaVehiculoDTO; // <-- IMPORT AGREGADO
import com.goldstein.gestor.models.PlanillaObservaciones;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PlanillaObservacionesMapper {
    @Autowired
    private PlanillaVehiculoMapper baseMapper;

    public PlanillaObservacionesDTO toDTO(PlanillaObservaciones entity) {
        if (entity == null) return null;

        PlanillaVehiculoDTO baseDto = baseMapper.toDTO(entity);
        PlanillaObservacionesDTO dto = new PlanillaObservacionesDTO();

        // Campos base
        dto.setId(baseDto.getId());
        dto.setFechaCreacion(baseDto.getFechaCreacion());
        dto.setCreadoPor(baseDto.getCreadoPor());
        dto.setObservacionGeneral(baseDto.getObservacionGeneral());
        dto.setEstado(baseDto.getEstado());
        dto.setVehiculoId(baseDto.getVehiculoId());
        dto.setTipoPlanilla(baseDto.getTipoPlanilla());

        // Campos hijos
        dto.setComentarioMecanico(entity.getComentarioMecanico());
        dto.setComentarioCliente(entity.getComentarioCliente());
        return dto;
    }

    /**
     * MÉTODO toEntity AGREGADO
     * (Necesario para el ServiceImpl)
     */
    public PlanillaObservaciones toEntity(PlanillaObservacionesDTO dto) {
        if (dto == null) return null;

        PlanillaObservaciones entity = new PlanillaObservaciones();

        // 1. Usa el Helper para campos base
        baseMapper.updateEntityFromDto(entity, dto);

        // 2. Setear campos hijos
        entity.setComentarioMecanico(dto.getComentarioMecanico());
        entity.setComentarioCliente(dto.getComentarioCliente());

        // El Vehiculo y TipoPlanilla se asignan en el Service
        return entity;
    }
}